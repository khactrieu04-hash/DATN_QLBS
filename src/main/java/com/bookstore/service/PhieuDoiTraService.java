package com.bookstore.service;

import com.bookstore.entity.PhieuDoiTraEntity;
import java.util.List;

public interface PhieuDoiTraService {
	List<PhieuDoiTraEntity> findAll();

	PhieuDoiTraEntity findById(Long id);

	PhieuDoiTraEntity save(PhieuDoiTraEntity entity);

	PhieuDoiTraEntity update(Long id, PhieuDoiTraEntity entity);

	void delete(Long id);
}
