package com.bookstore.api;

import com.bookstore.entity.PhieuDeXuatNhapEntity;
import com.bookstore.service.PhieuDeXuatNhapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/phieudexuatnhap")
@CrossOrigin
public class PhieuDeXuatNhapAPI {

	@Autowired
	private PhieuDeXuatNhapService service;

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_KHO')")
	@GetMapping
	public ResponseEntity<List<PhieuDeXuatNhapEntity>> getAll() {
		return ResponseEntity.ok(service.findAll());
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_KHO')")
	@PostMapping
	public ResponseEntity<PhieuDeXuatNhapEntity> create(@RequestBody PhieuDeXuatNhapEntity entity) {
		return ResponseEntity.ok(service.save(entity));
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_KHO')")
	@PutMapping("/{id}")
	public ResponseEntity<PhieuDeXuatNhapEntity> update(@PathVariable("id") Long id,
			@RequestBody PhieuDeXuatNhapEntity entity) {
		PhieuDeXuatNhapEntity updated = service.update(id, entity);
		return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
	