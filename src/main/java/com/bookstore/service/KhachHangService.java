package com.bookstore.service;

import com.bookstore.entity.KhachHangEntity;
import java.util.List;

public interface KhachHangService {
	List<KhachHangEntity> findAll();

	KhachHangEntity findById(Long id);

	KhachHangEntity save(KhachHangEntity entity);

	KhachHangEntity update(Long id, KhachHangEntity entity);

	void delete(Long id);
}
