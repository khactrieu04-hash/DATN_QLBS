package com.bookstore.service;

import com.bookstore.entity.ChiTietPhieuNhapEntity;
import java.util.List;

public interface ChiTietPhieuNhapService {
	List<ChiTietPhieuNhapEntity> findAll();

	ChiTietPhieuNhapEntity findById(Long id);

	ChiTietPhieuNhapEntity save(ChiTietPhieuNhapEntity entity);

	ChiTietPhieuNhapEntity update(Long id, ChiTietPhieuNhapEntity entity);

	void delete(Long id);
}
