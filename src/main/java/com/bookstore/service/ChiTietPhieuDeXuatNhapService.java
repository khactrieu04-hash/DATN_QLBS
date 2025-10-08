package com.bookstore.service;

import com.bookstore.entity.ChiTietPhieuDeXuatNhapEntity;
import java.util.List;

public interface ChiTietPhieuDeXuatNhapService {
	List<ChiTietPhieuDeXuatNhapEntity> findAll();

	ChiTietPhieuDeXuatNhapEntity findById(Long id);

	ChiTietPhieuDeXuatNhapEntity save(ChiTietPhieuDeXuatNhapEntity entity);

	ChiTietPhieuDeXuatNhapEntity update(Long id, ChiTietPhieuDeXuatNhapEntity entity);

	void delete(Long id);
}
