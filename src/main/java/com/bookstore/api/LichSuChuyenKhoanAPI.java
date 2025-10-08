package com.bookstore.api;

import com.bookstore.entity.LichSuChuyenKhoanEntity;
import com.bookstore.service.LichSuChuyenKhoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/lichsuchuyenkhoan")
@CrossOrigin
public class LichSuChuyenKhoanAPI {

	@Autowired
	private LichSuChuyenKhoanService service;

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@GetMapping
	public ResponseEntity<List<LichSuChuyenKhoanEntity>> getAll() {
		return ResponseEntity.ok(service.findAll());
	}
}
