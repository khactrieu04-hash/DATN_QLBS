package com.bookstore.api;

import com.bookstore.entity.GioHangEntity;
import com.bookstore.service.GioHangService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/giohang")
@CrossOrigin
public class GioHangAPI {

	@Autowired
	private GioHangService service;

	// NV_BANHANG & ADMIN, CHUCUAHANG có thể xem và cập nhật giỏ hàng
	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
	@GetMapping
	public ResponseEntity<List<GioHangEntity>> getAll() {
		return ResponseEntity.ok(service.findAll());
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
	@PostMapping
	public ResponseEntity<GioHangEntity> create(@RequestBody GioHangEntity entity) {
		return ResponseEntity.ok(service.save(entity));
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
	@PutMapping("/{id}")
	public ResponseEntity<GioHangEntity> update(@PathVariable("id") Long id, @RequestBody GioHangEntity entity) {
		GioHangEntity updated = service.update(id, entity);
		return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
