package com.bookstore.service;

import java.util.List;

import com.bookstore.entity.PhieuKiemKhoEntity;

public interface PhieuKiemKhoService {
	List<PhieuKiemKhoEntity> findAll();

	PhieuKiemKhoEntity findById(Long id);

	PhieuKiemKhoEntity save(PhieuKiemKhoEntity entity);

	PhieuKiemKhoEntity update(Long id, PhieuKiemKhoEntity entity);

	void delete(Long id);
}
