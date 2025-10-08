package com.bookstore.api;

import com.bookstore.entity.PhieuNhapEntity;
import com.bookstore.service.PhieuNhapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/phieunhap")
@CrossOrigin
public class PhieuNhapAPI {

	@Autowired
	private PhieuNhapService service;

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_KHO')")
	@GetMapping
	public ResponseEntity<List<PhieuNhapEntity>> getAll() {
		return ResponseEntity.ok(service.findAll());
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_KHO')")
	@PostMapping
	public ResponseEntity<PhieuNhapEntity> create(@RequestBody PhieuNhapEntity entity) {
		return ResponseEntity.ok(service.save(entity));
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_KHO')")
	@PutMapping("/{id}")
	public ResponseEntity<PhieuNhapEntity> update(@PathVariable("id") Long id, @RequestBody PhieuNhapEntity entity) {
		PhieuNhapEntity updated = service.update(id, entity);
		return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
