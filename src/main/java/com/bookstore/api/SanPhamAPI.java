package com.bookstore.api;

import com.bookstore.entity.SanPhamEntity;
import com.bookstore.service.SanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/sanpham")
@CrossOrigin
public class SanPhamAPI {

    @Autowired
    private SanPhamService service;

    // ADMIN, CHUCUAHANG, NV_BANHANG đều xem được
    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
    @GetMapping
    public ResponseEntity<List<SanPhamEntity>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {
        SanPhamEntity sp = service.findById(id);
        if (sp == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(sp);
    }

    // ✅ Chỉ ADMIN và CHUCUAHANG được thêm, sửa, xóa
    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
    @PostMapping
    public ResponseEntity<SanPhamEntity> create(@RequestBody SanPhamEntity entity) {
        return ResponseEntity.ok(service.save(entity));
    }

    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
    @PutMapping("/{id}")
    public ResponseEntity<SanPhamEntity> update(@PathVariable("id") Long id, @RequestBody SanPhamEntity entity) {
        SanPhamEntity updated = service.update(id, entity);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
