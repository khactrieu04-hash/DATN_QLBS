package com.bookstore.service;

import com.bookstore.entity.LoaiSanPhamEntity;
import java.util.List;

public interface LoaiSanPhamService {
    List<LoaiSanPhamEntity> findAll();
    LoaiSanPhamEntity findById(Long id);
    LoaiSanPhamEntity save(LoaiSanPhamEntity entity);
    LoaiSanPhamEntity update(Long id, LoaiSanPhamEntity entity);
    void delete(Long id);
}
