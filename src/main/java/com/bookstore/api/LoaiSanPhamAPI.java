package com.bookstore.api;

import com.bookstore.entity.LoaiSanPhamEntity;
import com.bookstore.service.LoaiSanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/loaisanpham")
@CrossOrigin
public class LoaiSanPhamAPI {

	@Autowired
	private LoaiSanPhamService service;

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
	@GetMapping
	public ResponseEntity<List<LoaiSanPhamEntity>> getAll() {
		return ResponseEntity.ok(service.findAll());
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@PostMapping
	public ResponseEntity<LoaiSanPhamEntity> create(@RequestBody LoaiSanPhamEntity entity) {
		return ResponseEntity.ok(service.save(entity));
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@PutMapping("/{id}")
	public ResponseEntity<LoaiSanPhamEntity> update(@PathVariable("id") Long id, @RequestBody LoaiSanPhamEntity entity) {
		LoaiSanPhamEntity updated = service.update(id, entity);
		return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
