package com.bookstore.api;

import com.bookstore.entity.ChiTietPhieuNhapEntity;
import com.bookstore.service.ChiTietPhieuNhapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/chitietphieunhap")
@CrossOrigin
public class ChiTietPhieuNhapAPI {

	@Autowired
	private ChiTietPhieuNhapService service;

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_KHO')")
	@GetMapping
	public ResponseEntity<List<ChiTietPhieuNhapEntity>> getAll() {
		return ResponseEntity.ok(service.findAll());
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_KHO')")
	@PostMapping
	public ResponseEntity<ChiTietPhieuNhapEntity> create(@RequestBody ChiTietPhieuNhapEntity entity) {
		return ResponseEntity.ok(service.save(entity));
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_KHO')")
	@PutMapping("/{id}")
	public ResponseEntity<ChiTietPhieuNhapEntity> update(@PathVariable("id") Long id,
			@RequestBody ChiTietPhieuNhapEntity entity) {
		ChiTietPhieuNhapEntity updated = service.update(id, entity);
		return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
