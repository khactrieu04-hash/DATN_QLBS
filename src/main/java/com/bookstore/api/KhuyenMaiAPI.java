package com.bookstore.api;

import com.bookstore.entity.KhuyenMaiEntity;
import com.bookstore.service.KhuyenMaiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/khuyenmai")
@CrossOrigin
public class KhuyenMaiAPI {

	@Autowired
	private KhuyenMaiService service;

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
	@GetMapping
	public ResponseEntity<List<KhuyenMaiEntity>> getAll() {
		return ResponseEntity.ok(service.findAll());
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@PostMapping
	public ResponseEntity<KhuyenMaiEntity> create(@RequestBody KhuyenMaiEntity entity) {
		return ResponseEntity.ok(service.save(entity));
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@PutMapping("/{id}")
	public ResponseEntity<KhuyenMaiEntity> update(@PathVariable("id") Long id, @RequestBody KhuyenMaiEntity entity) {
		KhuyenMaiEntity updated = service.update(id, entity);
		return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
