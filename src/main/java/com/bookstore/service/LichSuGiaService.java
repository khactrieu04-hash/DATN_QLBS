package com.bookstore.service;

import com.bookstore.entity.LichSuGiaEntity;
import java.util.List;

public interface LichSuGiaService {
    List<LichSuGiaEntity> findAll();
    LichSuGiaEntity findById(Long id);
    LichSuGiaEntity save(LichSuGiaEntity entity);
    LichSuGiaEntity update(Long id, LichSuGiaEntity entity);
    void delete(Long id);
}
