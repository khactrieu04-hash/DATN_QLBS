package com.bookstore.api;

import com.bookstore.entity.ChiTietHoaDonEntity;
import com.bookstore.service.ChiTietHoaDonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/chitiethoadon")
@CrossOrigin
public class ChiTietHoaDonAPI {

	@Autowired
	private ChiTietHoaDonService service;

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
	@GetMapping
	public ResponseEntity<List<ChiTietHoaDonEntity>> getAll() {
		return ResponseEntity.ok(service.findAll());
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
	@PostMapping
	public ResponseEntity<ChiTietHoaDonEntity> create(@RequestBody ChiTietHoaDonEntity entity) {
		return ResponseEntity.ok(service.save(entity));
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
	@PutMapping("/{id}")
	public ResponseEntity<ChiTietHoaDonEntity> update(@PathVariable("id") Long id, @RequestBody ChiTietHoaDonEntity entity) {
		ChiTietHoaDonEntity updated = service.update(id, entity);
		return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
