package bookstore.order;

import bookstore.catalog.Book;

import java.util.Optional;

import org.salespointframework.inventory.UniqueInventory;
import org.salespointframework.inventory.UniqueInventoryItem;
import org.salespointframework.order.Cart;
import org.salespointframework.order.Order;
import org.salespointframework.order.OrderManagement;
import org.salespointframework.payment.Cash;
import org.salespointframework.quantity.Quantity;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.web.LoggedIn;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Chức năng 3 – Giỏ hàng (Cart của Salespoint, lưu trong session).
 * Chức năng 4 – Đặt hàng: OrderManagement thanh toán + hoàn tất đơn;
 * Salespoint tự trừ kho (InventoryListeners) và tự ghi sổ kế toán (Accountancy).
 */
@Controller
@PreAuthorize("hasRole('CUSTOMER')")
@SessionAttributes("cart")
class OrderController {

	private final OrderManagement<Order> orderManagement;
	private final UniqueInventory<UniqueInventoryItem> inventory;

	OrderController(OrderManagement<Order> orderManagement, UniqueInventory<UniqueInventoryItem> inventory) {
		this.orderManagement = orderManagement;
		this.inventory = inventory;
	}

	@ModelAttribute("cart")
	Cart initializeCart() {
		return new Cart();
	}

	@PostMapping("/cart")
	String addToCart(@RequestParam("pid") Book book, @RequestParam("number") int number,
			@ModelAttribute Cart cart, RedirectAttributes flash) {

		var amount = Quantity.of(Math.max(1, number));
		var wanted = cart.getQuantity(book).add(amount);

		if (!inventory.findByProduct(book).map(item -> item.hasSufficientQuantity(wanted)).orElse(false)) {
			flash.addFlashAttribute("error", "Không đủ sách trong kho.");
			return "redirect:/book/" + book.getId();
		}

		cart.addOrUpdateItem(book, amount);

		return "redirect:/cart";
	}

	@GetMapping("/cart")
	String cart() {
		return "cart";
	}

	@PostMapping("/cart/remove")
	String removeFromCart(@RequestParam("item") String itemId, @ModelAttribute Cart cart) {

		cart.removeItem(itemId);

		return "redirect:/cart";
	}

	@PostMapping("/checkout")
	String checkout(@ModelAttribute Cart cart, @LoggedIn Optional<UserAccount> account, RedirectAttributes flash) {

		return account.map(user -> {

			var order = cart.addItemsTo(new Order(user.getId(), Cash.CASH));

			orderManagement.payOrder(order);      // → Accountancy tự ghi doanh thu
			orderManagement.completeOrder(order); // → Inventory tự trừ kho

			cart.clear();
			flash.addFlashAttribute("message", "Đặt hàng thành công! Tổng tiền: " + order.getTotal());

			return "redirect:/books";

		}).orElse("redirect:/cart");
	}
}
