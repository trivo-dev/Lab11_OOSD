package bookstore.catalog;

import jakarta.persistence.Entity;

import javax.money.MonetaryAmount;

import org.salespointframework.catalog.Product;

/**
 * Sách = Product của Salespoint + tác giả, mô tả.
 * Id, tên, giá, thể loại (categories) đã có sẵn trong {@link Product}.
 */
@Entity
public class Book extends Product {

	private String author;
	private String description;

	@SuppressWarnings({ "unused", "deprecation" })
	private Book() {}

	public Book(String title, String author, MonetaryAmount price, String category, String description) {

		super(title, price);

		this.author = author;
		this.description = description;

		addCategory(category);
	}

	public String getAuthor() {
		return author;
	}

	public String getDescription() {
		return description;
	}
}
