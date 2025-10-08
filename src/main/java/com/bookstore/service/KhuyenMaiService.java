package com.bookstore.service;

import com.bookstore.entity.KhuyenMaiEntity;
import java.util.List;

public interface KhuyenMaiService {
    List<KhuyenMaiEntity> findAll();
    KhuyenMaiEntity findById(Long id);
    KhuyenMaiEntity save(KhuyenMaiEntity entity);
    KhuyenMaiEntity update(Long id, KhuyenMaiEntity entity);
    void delete(Long id);
}
