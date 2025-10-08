package com.bookstore.service.impl;

import com.bookstore.entity.SanPhamEntity;
import com.bookstore.repository.SanPhamRepository;
import com.bookstore.service.SanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SanPhamServiceImpl implements SanPhamService {

	@Autowired
	private SanPhamRepository repo;

	@Override
	public List<SanPhamEntity> findAll() {
		return repo.findAll();
	}

	@Override
	public SanPhamEntity findById(Long id) {
		return repo.findById(id).orElse(null);
	}

	@Override
	public SanPhamEntity save(SanPhamEntity entity) {
		return repo.save(entity);
	}

	@Override
	public SanPhamEntity update(Long id, SanPhamEntity entity) {
		SanPhamEntity old = findById(id);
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
