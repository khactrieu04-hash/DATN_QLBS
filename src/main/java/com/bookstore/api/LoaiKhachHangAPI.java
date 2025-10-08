package com.bookstore.api;

import com.bookstore.entity.LoaiKhachHangEntity;
import com.bookstore.service.LoaiKhachHangService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/loaikhachhang")
@CrossOrigin
public class LoaiKhachHangAPI {

    @Autowired
    private LoaiKhachHangService service;

    // ADMIN & CHUCUAHANG toàn quyền
    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
    @GetMapping
    public ResponseEntity<List<LoaiKhachHangEntity>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
    @GetMapping("/{id}")
    public ResponseEntity<LoaiKhachHangEntity> getById(@PathVariable("id") Long id) {
        LoaiKhachHangEntity entity = service.findById(id);
        return entity != null ? ResponseEntity.ok(entity) : ResponseEntity.notFound().build();
    }

    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
    @PostMapping
    public ResponseEntity<LoaiKhachHangEntity> create(@RequestBody LoaiKhachHangEntity entity) {
        return ResponseEntity.ok(service.save(entity));
    }

    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
    @PutMapping("/{id}")
    public ResponseEntity<LoaiKhachHangEntity> update(@PathVariable("id") Long id, @RequestBody LoaiKhachHangEntity entity) {
        LoaiKhachHangEntity updated = service.update(id, entity);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
