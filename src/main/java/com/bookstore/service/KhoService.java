package com.bookstore.service;

import com.bookstore.entity.KhoEntity;
import java.util.List;

public interface KhoService {
	List<KhoEntity> findAll();

	KhoEntity findById(Long id);

	KhoEntity save(KhoEntity entity);

	KhoEntity update(Long id, KhoEntity entity);

	void delete(Long id);
}
