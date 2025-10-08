package com.bookstore.service.impl;

import com.bookstore.entity.TaiKhoanEntity;
import com.bookstore.repository.TaiKhoanRepository;
import com.bookstore.service.TaiKhoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaiKhoanServiceImpl implements TaiKhoanService {

	@Autowired
	private TaiKhoanRepository repo;

	@Override
	public List<TaiKhoanEntity> findAll() {
		return repo.findAll();
	}

	@Override
	public TaiKhoanEntity findById(Long id) {
		return repo.findById(id).orElse(null);
	}

	@Override
	public TaiKhoanEntity save(TaiKhoanEntity entity) {
		return repo.save(entity);
	}

	@Override
	public TaiKhoanEntity update(Long id, TaiKhoanEntity entity) {
		TaiKhoanEntity old = findById(id);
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
