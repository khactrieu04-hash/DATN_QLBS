package com.bookstore.service;

import com.bookstore.entity.NhanVienEntity;
import java.util.List;

public interface NhanVienService {
	List<NhanVienEntity> findAll();

	NhanVienEntity findById(Long id);

	NhanVienEntity save(NhanVienEntity entity);

	NhanVienEntity update(Long id, NhanVienEntity entity);

	void delete(Long id);
}
