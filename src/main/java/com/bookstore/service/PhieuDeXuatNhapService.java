package com.bookstore.service;

import com.bookstore.entity.PhieuDeXuatNhapEntity;
import java.util.List;

public interface PhieuDeXuatNhapService {
	List<PhieuDeXuatNhapEntity> findAll();

	PhieuDeXuatNhapEntity findById(Long id);

	PhieuDeXuatNhapEntity save(PhieuDeXuatNhapEntity entity);

	PhieuDeXuatNhapEntity update(Long id, PhieuDeXuatNhapEntity entity);

	void delete(Long id);
}
