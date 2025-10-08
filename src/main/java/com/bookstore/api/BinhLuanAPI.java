package com.bookstore.api;

import com.bookstore.entity.BinhLuanEntity;
import com.bookstore.service.BinhLuanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/binhluan")
@CrossOrigin
public class BinhLuanAPI {

	@Autowired
	private BinhLuanService service;

	// Ai cũng có thể xem bình luận
	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
	@GetMapping
	public ResponseEntity<List<BinhLuanEntity>> getAll() {
		return ResponseEntity.ok(service.findAll());
	}

	// NV_BANHANG, ADMIN, CHUCUAHANG được tạo bình luận
	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
	@PostMapping
	public ResponseEntity<BinhLuanEntity> create(@RequestBody BinhLuanEntity entity) {
		return ResponseEntity.ok(service.save(entity));
	}

	// ADMIN & CHUCUAHANG được chỉnh sửa / xóa
	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@PutMapping("/{id}")
	public ResponseEntity<BinhLuanEntity> update(@PathVariable("id") Long id, @RequestBody BinhLuanEntity entity) {
		BinhLuanEntity updated = service.update(id, entity);
		return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
