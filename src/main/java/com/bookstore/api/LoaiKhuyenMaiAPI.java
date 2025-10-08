package com.bookstore.api;

import com.bookstore.entity.LoaiKhuyenMaiEntity;
import com.bookstore.service.LoaiKhuyenMaiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/loaikhuyenmai")
@CrossOrigin
public class LoaiKhuyenMaiAPI {

	@Autowired
	private LoaiKhuyenMaiService service;

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
	@GetMapping
	public ResponseEntity<List<LoaiKhuyenMaiEntity>> getAll() {
		return ResponseEntity.ok(service.findAll());
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@PostMapping
	public ResponseEntity<LoaiKhuyenMaiEntity> create(@RequestBody LoaiKhuyenMaiEntity entity) {
		return ResponseEntity.ok(service.save(entity));
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@PutMapping("/{id}")
	public ResponseEntity<LoaiKhuyenMaiEntity> update(@PathVariable("id") Long id, @RequestBody LoaiKhuyenMaiEntity entity) {
		LoaiKhuyenMaiEntity updated = service.update(id, entity);
		return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
