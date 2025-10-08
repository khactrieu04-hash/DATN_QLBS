package com.bookstore.api;

import com.bookstore.entity.NhaCungCapEntity;
import com.bookstore.service.NhaCungCapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/nhacungcap")
@CrossOrigin
public class NhaCungCapAPI {

	@Autowired
	private NhaCungCapService service;

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_KHO')")
	@GetMapping
	public ResponseEntity<List<NhaCungCapEntity>> getAll() {
		return ResponseEntity.ok(service.findAll());
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_KHO')")
	@PostMapping
	public ResponseEntity<NhaCungCapEntity> create(@RequestBody NhaCungCapEntity entity) {
		return ResponseEntity.ok(service.save(entity));
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@PutMapping("/{id}")
	public ResponseEntity<NhaCungCapEntity> update(@PathVariable("id") Long id, @RequestBody NhaCungCapEntity entity) {
		NhaCungCapEntity updated = service.update(id, entity);
		return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
