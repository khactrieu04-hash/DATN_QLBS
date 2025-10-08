package com.bookstore.service.impl;

import com.bookstore.entity.HoaDonEntity;
import com.bookstore.repository.HoaDonRepository;
import com.bookstore.service.HoaDonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HoaDonServiceImpl implements HoaDonService {

	@Autowired
	private HoaDonRepository repo;

	@Override
	public List<HoaDonEntity> findAll() {
		return repo.findAll();
	}

	@Override
	public HoaDonEntity findById(Long id) {
		return repo.findById(id).orElse(null);
	}

	@Override
	public HoaDonEntity save(HoaDonEntity entity) {
		return repo.save(entity);
	}

	@Override
	public HoaDonEntity update(Long id, HoaDonEntity entity) {
		HoaDonEntity old = findById(id);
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
