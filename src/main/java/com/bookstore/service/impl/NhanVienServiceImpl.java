package com.bookstore.service.impl;

import com.bookstore.entity.NhanVienEntity;
import com.bookstore.repository.NhanVienRepository;
import com.bookstore.service.NhanVienService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NhanVienServiceImpl implements NhanVienService {

	@Autowired
	private NhanVienRepository repo;

	@Override
	public List<NhanVienEntity> findAll() {
		return repo.findAll();
	}

	@Override
	public NhanVienEntity findById(Long id) {
		return repo.findById(id).orElse(null);
	}

	@Override
	public NhanVienEntity save(NhanVienEntity entity) {
		return repo.save(entity);
	}

	@Override
	public NhanVienEntity update(Long id, NhanVienEntity entity) {
		NhanVienEntity old = findById(id);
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
