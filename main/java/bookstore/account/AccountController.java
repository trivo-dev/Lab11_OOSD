package bookstore.account;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import org.salespointframework.useraccount.Password.UnencryptedPassword;
import org.salespointframework.useraccount.Role;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.stereotype.Controller;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Chức năng 1 – Đăng ký / đăng nhập. Không cần entity Customer riêng:
 * UserAccount của Salespoint đã có username, mật khẩu (mã hóa), email, họ tên, vai trò.
 * Đăng nhập/đăng xuất do Salespoint + Spring Security lo (xem BookStore.java).
 */
@Controller
class AccountController {

	static final Role CUSTOMER = Role.of("CUSTOMER");

	private final UserAccountManagement userAccounts;

	AccountController(UserAccountManagement userAccounts) {
		this.userAccounts = userAccounts;
	}

	@GetMapping("/register")
	String register(RegistrationForm form) {
		return "register";
	}

	@PostMapping("/register")
	String register(@Valid RegistrationForm form, Errors errors) {

		if (form.username() != null && userAccounts.findByUsername(form.username()).isPresent()) {
			errors.rejectValue("username", "taken", "Tên đăng nhập đã tồn tại.");
		}

		if (errors.hasErrors()) {
			return "register";
		}

		var account = userAccounts.create(form.username(), UnencryptedPassword.of(form.password()), form.email(), CUSTOMER);
		account.setFirstname(form.fullName());
		userAccounts.save(account);

		return "redirect:/login?registered";
	}

	record RegistrationForm(@NotBlank @Size(min = 3) String username, @NotBlank @Size(min = 3) String password,
			@NotBlank @Email String email, @NotBlank String fullName) {}
}
