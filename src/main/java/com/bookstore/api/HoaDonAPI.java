package com.bookstore.api;

import com.bookstore.entity.HoaDonEntity;
import com.bookstore.service.HoaDonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/hoadon")
@CrossOrigin
public class HoaDonAPI {

    @Autowired
    private HoaDonService service;

    // ADMIN, CHUCUAHANG, NV_BANHANG được xem
    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
    @GetMapping
    public ResponseEntity<List<HoaDonEntity>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // ADMIN, CHUCUAHANG, NV_BANHANG tạo hóa đơn
    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
    @PostMapping
    public ResponseEntity<HoaDonEntity> create(@RequestBody HoaDonEntity entity) {
        return ResponseEntity.ok(service.save(entity));
    }

    // ADMIN, CHUCUAHANG, NV_BANHANG cập nhật
    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG','NV_BANHANG')")
    @PutMapping("/{id}")
    public ResponseEntity<HoaDonEntity> update(@PathVariable("id") Long id, @RequestBody HoaDonEntity entity) {
        HoaDonEntity updated = service.update(id, entity);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    // ADMIN & CHUCUAHANG được phép xóa
    @PreAuthorize("hasAnyRole('ADMIN','CHUCUAHANG')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
