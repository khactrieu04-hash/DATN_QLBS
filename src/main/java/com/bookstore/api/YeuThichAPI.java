package com.bookstore.api;

import com.bookstore.entity.YeuThichEntity;
import com.bookstore.service.YeuThichService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/yeuthich")
@CrossOrigin
public class YeuThichAPI {

	@Autowired
	private YeuThichService service;

	// NV_BANHANG, ADMIN, CHUCUAHANG xem danh sách yêu thích
	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
	@GetMapping
	public ResponseEntity<List<YeuThichEntity>> getAll() {
		return ResponseEntity.ok(service.findAll());
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
	@PostMapping
	public ResponseEntity<YeuThichEntity> create(@RequestBody YeuThichEntity entity) {
		return ResponseEntity.ok(service.save(entity));
	}

	@PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
