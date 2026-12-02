package bookstore.inventory;

import bookstore.catalog.Book;

import org.salespointframework.inventory.UniqueInventory;
import org.salespointframework.inventory.UniqueInventoryItem;
import org.salespointframework.quantity.Quantity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/** Chức năng 5 – Quản lý kho: xem tồn, nhập thêm hàng (chỉ ADMIN). */
@Controller
@PreAuthorize("hasRole('ADMIN')")
class InventoryController {

	private final UniqueInventory<UniqueInventoryItem> inventory;

	InventoryController(UniqueInventory<UniqueInventoryItem> inventory) {
		this.inventory = inventory;
	}

	@GetMapping("/stock")
	String stock(Model model) {

		model.addAttribute("stock", inventory.findAll());

		return "stock";
	}

	@PostMapping("/stock/restock")
	String restock(@RequestParam("pid") Book book, @RequestParam("amount") int amount) {

		inventory.findByProduct(book).ifPresent(item -> {
			item.increaseQuantity(Quantity.of(Math.max(1, amount)));
			inventory.save(item);
		});

		return "redirect:/stock";
	}
}
