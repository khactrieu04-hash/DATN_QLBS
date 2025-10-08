package com.bookstore.service;

import com.bookstore.entity.LichSuChuyenKhoanEntity;
import java.util.List;

public interface LichSuChuyenKhoanService {
	List<LichSuChuyenKhoanEntity> findAll();

	LichSuChuyenKhoanEntity findById(Long id);

	LichSuChuyenKhoanEntity save(LichSuChuyenKhoanEntity entity);

	LichSuChuyenKhoanEntity update(Long id, LichSuChuyenKhoanEntity entity);

	void delete(Long id);
}
