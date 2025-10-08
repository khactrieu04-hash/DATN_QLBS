package com.bookstore.service;

import com.bookstore.entity.HoaDonEntity;
import java.util.List;

public interface HoaDonService {
	List<HoaDonEntity> findAll();

	HoaDonEntity findById(Long id);

	HoaDonEntity save(HoaDonEntity entity);

	HoaDonEntity update(Long id, HoaDonEntity entity);

	void delete(Long id);
}
