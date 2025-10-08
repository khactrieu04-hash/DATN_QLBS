package com.bookstore.api;

import com.bookstore.entity.TaiKhoanEntity;
import com.bookstore.service.TaiKhoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/taikhoan")
@CrossOrigin
public class TaiKhoanAPI {

    @Autowired
    private TaiKhoanService service;

    // ✅ ADMIN & CHUCUAHANG toàn quyền
    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
    @GetMapping
    public ResponseEntity<List<TaiKhoanEntity>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
    @GetMapping("/{id}")
    public ResponseEntity<TaiKhoanEntity> getById(@PathVariable("id") Long id) {
        TaiKhoanEntity entity = service.findById(id);
        return entity != null ? ResponseEntity.ok(entity) : ResponseEntity.notFound().build();
    }

    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
    @PostMapping
    public ResponseEntity<TaiKhoanEntity> create(@RequestBody TaiKhoanEntity entity) {
        return ResponseEntity.ok(service.save(entity));
    }

    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
    @PutMapping("/{id}")
    public ResponseEntity<TaiKhoanEntity> update(@PathVariable("id") Long id, @RequestBody TaiKhoanEntity entity) {
        TaiKhoanEntity updated = service.update(id, entity);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
