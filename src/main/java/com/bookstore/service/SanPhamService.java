package com.bookstore.service;

import com.bookstore.entity.SanPhamEntity;
import java.util.List;

public interface SanPhamService {
	List<SanPhamEntity> findAll();

	SanPhamEntity findById(Long id);

	SanPhamEntity save(SanPhamEntity entity);

	SanPhamEntity update(Long id, SanPhamEntity entity);

	void delete(Long id);

}
