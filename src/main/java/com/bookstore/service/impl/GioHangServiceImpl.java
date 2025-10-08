package com.bookstore.service.impl;

import com.bookstore.entity.GioHangEntity;
import com.bookstore.repository.GioHangRepository;
import com.bookstore.service.GioHangService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GioHangServiceImpl implements GioHangService {

	@Autowired
	private GioHangRepository repo;

	@Override
	public List<GioHangEntity> findAll() {
		return repo.findAll();
	}

	@Override
	public GioHangEntity findById(Long id) {
		return repo.findById(id).orElse(null);
	}

	@Override
	public GioHangEntity save(GioHangEntity entity) {
		return repo.save(entity);
	}

	@Override
	public GioHangEntity update(Long id, GioHangEntity entity) {
		GioHangEntity old = findById(id);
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
