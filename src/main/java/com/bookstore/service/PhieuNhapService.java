package com.bookstore.service;

import com.bookstore.entity.PhieuNhapEntity;
import java.util.List;

public interface PhieuNhapService {
	List<PhieuNhapEntity> findAll();

	PhieuNhapEntity findById(Long id);

	PhieuNhapEntity save(PhieuNhapEntity entity);

	PhieuNhapEntity update(Long id, PhieuNhapEntity entity);

	void delete(Long id);
}
