package bookstore.catalog;

import java.util.Optional;

import org.salespointframework.inventory.InventoryItem;
import org.salespointframework.inventory.UniqueInventory;
import org.salespointframework.inventory.UniqueInventoryItem;
import org.salespointframework.quantity.Quantity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
class CatalogController {

	private final BookCatalog catalog;
	private final UniqueInventory<UniqueInventoryItem> inventory;

	CatalogController(BookCatalog catalog, UniqueInventory<UniqueInventoryItem> inventory) {
		this.catalog = catalog;
		this.inventory = inventory;
	}

	// Chức năng 2 – Xem, tìm kiếm, lọc sách theo thể loại
	@GetMapping("/books")
	String books(@RequestParam Optional<String> q, @RequestParam Optional<String> category, Model model) {

		var books = q.filter(StringUtils::hasText).map(catalog::findByNameContainingIgnoreCase)
				.or(() -> category.filter(StringUtils::hasText).map(catalog::findByCategory))
				.orElseGet(catalog::findAll);

		var categories = catalog.findAll().stream()
				.flatMap(book -> book.getCategories().stream())
				.distinct().sorted().toList();

		model.addAttribute("books", books);
		model.addAttribute("categories", categories);
		model.addAttribute("q", q.orElse(""));
		model.addAttribute("category", category.orElse(""));

		return "catalog";
	}

	// Chức năng 2 – chi tiết sách + số lượng tồn kho
	@GetMapping("/book/{book}")
	String detail(@PathVariable Book book, Model model) {

		var quantity = inventory.findByProduct(book)
				.map(InventoryItem::getQuantity)
				.orElse(Quantity.NONE);

		model.addAttribute("book", book);
		model.addAttribute("quantity", quantity);
		model.addAttribute("orderable", quantity.isGreaterThan(Quantity.NONE));

		return "detail";
	}
}
