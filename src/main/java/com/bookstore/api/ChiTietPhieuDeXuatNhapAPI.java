package com.bookstore.api;

import com.bookstore.entity.ChiTietPhieuDeXuatNhapEntity;
import com.bookstore.service.ChiTietPhieuDeXuatNhapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/chitietdexuatnhap")
@CrossOrigin
public class ChiTietPhieuDeXuatNhapAPI {

	@Autowired
	private ChiTietPhieuDeXuatNhapService service;

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_KHO')")
	@GetMapping
	public ResponseEntity<List<ChiTietPhieuDeXuatNhapEntity>> getAll() {
		return ResponseEntity.ok(service.findAll());
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_KHO')")
	@PostMapping
	public ResponseEntity<ChiTietPhieuDeXuatNhapEntity> create(@RequestBody ChiTietPhieuDeXuatNhapEntity entity) {
		return ResponseEntity.ok(service.save(entity));
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_KHO')")
	@PutMapping("/{id}")
	public ResponseEntity<ChiTietPhieuDeXuatNhapEntity> update(@PathVariable("id") Long id,
			@RequestBody ChiTietPhieuDeXuatNhapEntity entity) {
		ChiTietPhieuDeXuatNhapEntity updated = service.update(id, entity);
		return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
