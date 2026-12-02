package bookstore.catalog;

import org.salespointframework.catalog.Catalog;
import org.springframework.data.util.Streamable;

/**
 * Kế thừa Catalog của Salespoint: đã có sẵn findAll, findByCategory, findByName, save...
 * Chỉ thêm một truy vấn tìm kiếm theo một phần tên sách (Spring Data tự sinh).
 */
public interface BookCatalog extends Catalog<Book> {

	Streamable<Book> findByNameContainingIgnoreCase(String name);
}
