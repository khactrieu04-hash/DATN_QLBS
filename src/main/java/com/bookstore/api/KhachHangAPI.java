package com.bookstore.api;

import com.bookstore.entity.KhachHangEntity;
import com.bookstore.service.KhachHangService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/khachhang")
@CrossOrigin
public class KhachHangAPI {

    @Autowired
    private KhachHangService service;

    // ADMIN, CHUCUAHANG, NV_BANHANG đều có thể xem danh sách KH
    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
    @GetMapping
    public ResponseEntity<List<KhachHangEntity>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
    @GetMapping("/{id}")
    public ResponseEntity<KhachHangEntity> getById(@PathVariable("id") Long id) {
        KhachHangEntity entity = service.findById(id);
        return entity != null ? ResponseEntity.ok(entity) : ResponseEntity.notFound().build();
    }

    // NV_BANHANG, ADMIN, CHUCUAHANG có thể thêm khách hàng mới
    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
    @PostMapping
    public ResponseEntity<KhachHangEntity> create(@RequestBody KhachHangEntity entity) {
        return ResponseEntity.ok(service.save(entity));
    }

    // Chỉ ADMIN & CHUCUAHANG mới được sửa hoặc xóa KH
    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
    @PutMapping("/{id}")
    public ResponseEntity<KhachHangEntity> update(@PathVariable("id") Long id, @RequestBody KhachHangEntity entity) {
        KhachHangEntity updated = service.update(id, entity);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
