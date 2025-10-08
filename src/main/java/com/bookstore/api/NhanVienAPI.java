package com.bookstore.api;

import com.bookstore.entity.NhanVienEntity;
import com.bookstore.service.NhanVienService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/nhanvien")
@CrossOrigin
public class NhanVienAPI {

	@Autowired
	private NhanVienService service;

	// ✅ ADMIN & CHUCUAHANG xem danh sách NV
	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@GetMapping
	public ResponseEntity<List<NhanVienEntity>> getAll() {
		return ResponseEntity.ok(service.findAll());
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@GetMapping("/{id}")
	public ResponseEntity<NhanVienEntity> getById(@PathVariable("id") Long id) {
		NhanVienEntity entity = service.findById(id);
		return entity != null ? ResponseEntity.ok(entity) : ResponseEntity.notFound().build();
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@PostMapping
	public ResponseEntity<NhanVienEntity> create(@RequestBody NhanVienEntity entity) {
		return ResponseEntity.ok(service.save(entity));
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@PutMapping("/{id}")
	public ResponseEntity<NhanVienEntity> update(@PathVariable("id") Long id, @RequestBody NhanVienEntity entity) {
		NhanVienEntity updated = service.update(id, entity);
		return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
