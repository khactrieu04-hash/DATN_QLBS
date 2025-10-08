package com.bookstore.service;

import com.bookstore.entity.GioHangEntity;
import java.util.List;

public interface GioHangService {
	List<GioHangEntity> findAll();

	GioHangEntity findById(Long id);

	GioHangEntity save(GioHangEntity entity);

	GioHangEntity update(Long id, GioHangEntity entity);

	void delete(Long id);
}
