package com.bookstore.api;

import com.bookstore.entity.LichSuGiaEntity;
import com.bookstore.service.LichSuGiaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/lichsugia")
@CrossOrigin
public class LichSuGiaAPI {

	@Autowired
	private LichSuGiaService service;

	// ✅ Ai cũng có thể xem (ADMIN, CHUCUAHANG, NV_BANHANG)
	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
	@GetMapping
	public ResponseEntity<List<LichSuGiaEntity>> getAll() {
		return ResponseEntity.ok(service.findAll());
	}

	// Chỉ ADMIN & CHUCUAHANG mới được thêm/sửa/xóa
	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@PostMapping
	public ResponseEntity<LichSuGiaEntity> create(@RequestBody LichSuGiaEntity entity) {
		return ResponseEntity.ok(service.save(entity));
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@PutMapping("/{id}")
	public ResponseEntity<LichSuGiaEntity> update(@PathVariable("id") Long id, @RequestBody LichSuGiaEntity entity) {
		LichSuGiaEntity updated = service.update(id, entity);
		return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
