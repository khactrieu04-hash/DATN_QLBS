package com.bookstore.api;

import java.sql.Timestamp;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookstore.entity.Role;
import com.bookstore.entity.TaiKhoanEntity;
import com.bookstore.repository.TaiKhoanRepository;
import com.bookstore.security.JwtUtil;
import com.bookstore.security.UserDetailsServiceImpl;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

	@Autowired
	private AuthenticationManager authManager;

	@Autowired
	private UserDetailsServiceImpl userDetailsService;

	@Autowired
	private JwtUtil jwtUtil;

	@Autowired
	private TaiKhoanRepository taiKhoanRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	// -------------------- LOGIN --------------------
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
		String username = request.get("username");
		String password = request.get("password");

		// Xác thực thông tin đăng nhập
		authManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));

		// Lấy thông tin người dùng
		UserDetails userDetails = userDetailsService.loadUserByUsername(username);

		// Sinh token JWT (chỉ cần username)
		String token = jwtUtil.generateToken(username);

		return ResponseEntity.ok(Map.of("token", token, "username", username, "roles", userDetails.getAuthorities()));
	}

	// -------------------- REGISTER USER --------------------
	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody TaiKhoanEntity request) {
		if (taiKhoanRepository.findByTenDangNhap(request.getTenDangNhap()).isPresent()) {
			return ResponseEntity.badRequest().body(Map.of("message", "❌ Tên đăng nhập đã tồn tại"));
		}

		TaiKhoanEntity user = new TaiKhoanEntity();
		user.setMaTK("TK" + System.currentTimeMillis());
		user.setTenDangNhap(request.getTenDangNhap());
		user.setMatKhau(passwordEncoder.encode(request.getMatKhau()));
		user.setVaiTro(Role.NV_BANHANG); // ✅ dùng enum Role
		user.setTrangThai(true);
		user.setNgayTao(new Timestamp(System.currentTimeMillis()));
		user.setNgayCapNhat(new Timestamp(System.currentTimeMillis()));

		taiKhoanRepository.save(user);

		return ResponseEntity.ok(Map.of("message", "✅ Đăng ký nhân viên bán hàng thành công", "username",
				user.getTenDangNhap(), "role", user.getVaiTro().name()));
	}

	// -------------------- REGISTER ADMIN --------------------
	@PostMapping("/register-admin")
	public ResponseEntity<?> registerAdmin(@RequestBody TaiKhoanEntity request) {
		if (taiKhoanRepository.findByTenDangNhap(request.getTenDangNhap()).isPresent()) {
			return ResponseEntity.badRequest().body(Map.of("message", "❌ Tên đăng nhập đã tồn tại"));
		}

		TaiKhoanEntity admin = new TaiKhoanEntity();
		admin.setMaTK("TK" + System.currentTimeMillis());
		admin.setTenDangNhap(request.getTenDangNhap());
		admin.setMatKhau(passwordEncoder.encode(request.getMatKhau()));
		admin.setVaiTro(Role.ADMIN);
		admin.setTrangThai(true);
		admin.setNgayTao(new Timestamp(System.currentTimeMillis()));
		admin.setNgayCapNhat(new Timestamp(System.currentTimeMillis()));

		taiKhoanRepository.save(admin);

		return ResponseEntity.ok(Map.of("message", "✅ Đăng ký ADMIN thành công", "username", admin.getTenDangNhap(),
				"role", admin.getVaiTro().name()));
	}
}
