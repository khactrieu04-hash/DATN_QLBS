package com.bookstore.api;

import com.bookstore.entity.PhieuDoiTraEntity;
import com.bookstore.service.PhieuDoiTraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/phieudoitra")
@CrossOrigin
public class PhieuDoiTraAPI {

	@Autowired
	private PhieuDoiTraService service;

	// NV_BANHANG, ADMIN, CHUCUAHANG có quyền xem & tạo phiếu đổi trả
	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
	@GetMapping
	public ResponseEntity<List<PhieuDoiTraEntity>> getAll() {
		return ResponseEntity.ok(service.findAll());
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
	@PostMapping
	public ResponseEntity<PhieuDoiTraEntity> create(@RequestBody PhieuDoiTraEntity entity) {
		return ResponseEntity.ok(service.save(entity));
	}

	// Chỉ ADMIN & CHUCUAHANG được phép xóa hoặc cập nhật
	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@PutMapping("/{id}")
	public ResponseEntity<PhieuDoiTraEntity> update(@PathVariable("id") Long id, @RequestBody PhieuDoiTraEntity entity) {
		PhieuDoiTraEntity updated = service.update(id, entity);
		return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
