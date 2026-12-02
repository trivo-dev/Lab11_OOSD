package bookstore;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;

/** Kiểm tra kiến trúc module (không phụ thuộc vòng) và sinh sơ đồ vào target/spring-modulith-docs. */
class ModularityTests {

	ApplicationModules modules = ApplicationModules.of(BookStore.class);

	@Test
	void verifiesModularStructure() {
		modules.verify();
	}

	@Test
	void writesDocumentation() {
		new Documenter(modules).writeDocumentation();
	}
}
