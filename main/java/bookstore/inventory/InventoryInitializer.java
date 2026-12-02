package bookstore.inventory;

import bookstore.catalog.BookCatalog;

import org.salespointframework.core.DataInitializer;
import org.salespointframework.inventory.UniqueInventory;
import org.salespointframework.inventory.UniqueInventoryItem;
import org.salespointframework.quantity.Quantity;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/** Mỗi đầu sách mẫu có 10 cuốn trong kho. */
@Component
@Order(30)
class InventoryInitializer implements DataInitializer {

	private final UniqueInventory<UniqueInventoryItem> inventory;
	private final BookCatalog catalog;

	InventoryInitializer(UniqueInventory<UniqueInventoryItem> inventory, BookCatalog catalog) {
		this.inventory = inventory;
		this.catalog = catalog;
	}

	@Override
	public void initialize() {

		catalog.findAll().forEach(book -> {
			if (inventory.findByProduct(book).isEmpty()) {
				inventory.save(new UniqueInventoryItem(book, Quantity.of(10)));
			}
		});
	}
}
