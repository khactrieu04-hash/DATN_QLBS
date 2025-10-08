package com.bookstore.service.impl;

import com.bookstore.entity.BinhLuanEntity;
import com.bookstore.repository.BinhLuanRepository;
import com.bookstore.service.BinhLuanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BinhLuanServiceImpl implements BinhLuanService {

	@Autowired
	private BinhLuanRepository repo;

	@Override
	public List<BinhLuanEntity> findAll() {
		return repo.findAll();
	}

	@Override
	public BinhLuanEntity findById(Long id) {
		return repo.findById(id).orElse(null);
	}

	@Override
	public BinhLuanEntity save(BinhLuanEntity entity) {
		return repo.save(entity);	
	}

	@Override
	public BinhLuanEntity update(Long id, BinhLuanEntity entity) {
		BinhLuanEntity old = findById(id);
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
