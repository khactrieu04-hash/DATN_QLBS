package com.bookstore.service;

import com.bookstore.entity.TaiKhoanEntity;
import java.util.List;

public interface TaiKhoanService {
	List<TaiKhoanEntity> findAll();

	TaiKhoanEntity findById(Long id);

	TaiKhoanEntity save(TaiKhoanEntity entity);

	TaiKhoanEntity update(Long id, TaiKhoanEntity entity);

	void delete(Long id);
}
