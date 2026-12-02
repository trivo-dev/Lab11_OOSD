package bookstore.account;

import org.salespointframework.core.DataInitializer;
import org.salespointframework.useraccount.Password.UnencryptedPassword;
import org.salespointframework.useraccount.Role;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/** Tài khoản mẫu: admin/123 (quản trị) và khach/123 (khách hàng). */
@Component
@Order(10)
class AccountDataInitializer implements DataInitializer {

	private final UserAccountManagement userAccounts;

	AccountDataInitializer(UserAccountManagement userAccounts) {
		this.userAccounts = userAccounts;
	}

	@Override
	public void initialize() {

		if (userAccounts.findByUsername("admin").isPresent()) {
			return;
		}

		userAccounts.create("admin", UnencryptedPassword.of("123"), "admin@bookstore.vn", Role.of("ADMIN"));

		var customer = userAccounts.create("khach", UnencryptedPassword.of("123"), "khach@bookstore.vn",
				AccountController.CUSTOMER);
		customer.setFirstname("Nguyễn Văn Khách");
		userAccounts.save(customer);
	}
}
