package com.bookstore.api;

import com.bookstore.entity.PhieuKiemKhoEntity;
import com.bookstore.service.PhieuKiemKhoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.util.List;

@RestController
@RequestMapping("/api/phieukiemkho")
@CrossOrigin(origins = "*")
public class PhieuKiemKhoAPI {

    @Autowired
    private PhieuKiemKhoService service;

    // 🔹 Lấy tất cả phiếu kiểm kho
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'CHUCUAHANG', 'NV_KHO')")
    public ResponseEntity<List<PhieuKiemKhoEntity>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // 🔹 Lấy 1 phiếu kiểm kho theo ID
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'CHUCUAHANG', 'NV_KHO')")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        PhieuKiemKhoEntity entity = service.findById(id);
        if (entity == null) {
            return ResponseEntity.badRequest().body("❌ Không tìm thấy phiếu kiểm kho với ID: " + id);
        }
        return ResponseEntity.ok(entity);
    }

    // 🔹 Tạo mới phiếu kiểm kho
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> create(@RequestBody PhieuKiemKhoEntity entity) {
        entity.setNgayTao(new Timestamp(System.currentTimeMillis()));
        entity.setNgayCapNhat(new Timestamp(System.currentTimeMillis()));
        PhieuKiemKhoEntity saved = service.save(entity);
        return ResponseEntity.ok(saved);
    }

    // 🔹 Cập nhật phiếu kiểm kho
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody PhieuKiemKhoEntity entity) {
        PhieuKiemKhoEntity updated = service.update(id, entity);
        if (updated == null) {
            return ResponseEntity.badRequest().body("❌ Không tìm thấy phiếu kiểm kho cần cập nhật!");
        }
        updated.setNgayCapNhat(new Timestamp(System.currentTimeMillis()));
        return ResponseEntity.ok(updated);
    }

    // 🔹 Xóa phiếu kiểm kho
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        PhieuKiemKhoEntity entity = service.findById(id);
        if (entity == null) {
            return ResponseEntity.badRequest().body("❌ Không tìm thấy phiếu kiểm kho cần xóa!");
        }
        service.delete(id);
        return ResponseEntity.ok("✅ Đã xóa phiếu kiểm kho ID: " + id);
    }
}
