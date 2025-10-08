package com.bookstore.service.impl;

import com.bookstore.entity.KhoEntity;
import com.bookstore.repository.KhoRepository;
import com.bookstore.service.KhoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class KhoServiceImpl implements KhoService {

	@Autowired
	private KhoRepository repo;

	@Override
	public List<KhoEntity> findAll() {
		return repo.findAll();
	}

	@Override
	public KhoEntity findById(Long id) {
		return repo.findById(id).orElse(null);
	}

	@Override
	public KhoEntity save(KhoEntity entity) {
		return repo.save(entity);
	}

	@Override
	public KhoEntity update(Long id, KhoEntity entity) {
		KhoEntity old = findById(id);
		if (old == null)
			return null;
		entity.setId(id);
		return repo.save(entity);
	}

	@Override
	public void delete(Long id) {
		repo.deleteById(id);
	}
}
