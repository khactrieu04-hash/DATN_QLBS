package com.bookstore.service;

import com.bookstore.entity.ChiTietHoaDonEntity;
import java.util.List;

public interface ChiTietHoaDonService {
	List<ChiTietHoaDonEntity> findAll();

	ChiTietHoaDonEntity findById(Long id);

	ChiTietHoaDonEntity save(ChiTietHoaDonEntity entity);

	ChiTietHoaDonEntity update(Long id, ChiTietHoaDonEntity entity);

	void delete(Long id);
}
