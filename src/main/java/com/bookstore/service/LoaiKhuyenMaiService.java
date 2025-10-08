package com.bookstore.service;

import com.bookstore.entity.LoaiKhuyenMaiEntity;
import java.util.List;

public interface LoaiKhuyenMaiService {
	List<LoaiKhuyenMaiEntity> findAll();

	LoaiKhuyenMaiEntity findById(Long id);

	LoaiKhuyenMaiEntity save(LoaiKhuyenMaiEntity entity);

	LoaiKhuyenMaiEntity update(Long id, LoaiKhuyenMaiEntity entity);

	void delete(Long id);
}
