package bookstore.catalog;

import org.javamoney.moneta.Money;
import org.salespointframework.core.DataInitializer;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/** Dữ liệu mẫu — DataInitializer của Salespoint tự chạy khi khởi động. */
@Component
@Order(20)
class CatalogDataInitializer implements DataInitializer {

	private final BookCatalog catalog;

	CatalogDataInitializer(BookCatalog catalog) {
		this.catalog = catalog;
	}

	@Override
	public void initialize() {

		if (catalog.findAll().iterator().hasNext()) {
			return;
		}

		catalog.save(new Book("Dế Mèn phiêu lưu ký", "Tô Hoài", vnd(45_000), "Văn học", "Truyện thiếu nhi kinh điển."));
		catalog.save(new Book("Số đỏ", "Vũ Trọng Phụng", vnd(68_000), "Văn học", "Tiểu thuyết trào phúng."));
		catalog.save(new Book("Tắt đèn", "Ngô Tất Tố", vnd(52_000), "Văn học", "Tiểu thuyết hiện thực."));
		catalog.save(new Book("Clean Code", "Robert C. Martin", vnd(320_000), "Công nghệ", "Viết mã sạch."));
		catalog.save(new Book("Design Patterns", "Gamma et al.", vnd(450_000), "Công nghệ", "23 mẫu thiết kế GoF."));
		catalog.save(new Book("Domain-Driven Design", "Eric Evans", vnd(520_000), "Công nghệ", "Thiết kế hướng miền."));
		catalog.save(new Book("Đắc nhân tâm", "Dale Carnegie", vnd(86_000), "Kỹ năng", "Nghệ thuật giao tiếp."));
		catalog.save(new Book("Nhà giả kim", "Paulo Coelho", vnd(79_000), "Văn học", "Hành trình theo đuổi ước mơ."));
		catalog.save(new Book("Sapiens", "Yuval Noah Harari", vnd(189_000), "Lịch sử", "Lược sử loài người."));
	}

	private static Money vnd(long amount) {
		return Money.of(amount, "VND");
	}
}
