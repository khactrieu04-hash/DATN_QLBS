package com.bookstore.service;

import com.bookstore.entity.BinhLuanEntity;
import java.util.List;

public interface BinhLuanService {
	List<BinhLuanEntity> findAll();

	BinhLuanEntity findById(Long id);

	BinhLuanEntity save(BinhLuanEntity entity);

	BinhLuanEntity update(Long id, BinhLuanEntity entity);

	void delete(Long id);
}
