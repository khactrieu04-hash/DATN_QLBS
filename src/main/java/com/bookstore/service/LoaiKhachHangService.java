package com.bookstore.service;

import com.bookstore.entity.LoaiKhachHangEntity;
import java.util.List;

public interface LoaiKhachHangService {
	List<LoaiKhachHangEntity> findAll();

	LoaiKhachHangEntity findById(Long id);

	LoaiKhachHangEntity save(LoaiKhachHangEntity entity);

	LoaiKhachHangEntity update(Long id, LoaiKhachHangEntity entity);

	void delete(Long id);
}
