package bookstore;

import static org.assertj.core.api.Assertions.assertThat;

import bookstore.catalog.BookCatalog;

import org.junit.jupiter.api.Test;
import org.salespointframework.inventory.UniqueInventory;
import org.salespointframework.inventory.UniqueInventoryItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BookStoreIntegrationTests {

	@Autowired BookCatalog catalog;
	@Autowired UniqueInventory<UniqueInventoryItem> inventory;

	@Test
	void initializesSampleBooksWithStock() {

		assertThat(catalog.findAll()).hasSize(9);
		assertThat(inventory.findAll()).hasSize(9);
		assertThat(catalog.findByNameContainingIgnoreCase("code")).hasSize(1);
		assertThat(catalog.findByCategory("Công nghệ")).hasSize(3);
	}
}
