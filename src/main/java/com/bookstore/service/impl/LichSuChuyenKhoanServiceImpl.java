package com.bookstore.service.impl;

import com.bookstore.entity.LichSuChuyenKhoanEntity;
import com.bookstore.repository.LichSuChuyenKhoanRepository;
import com.bookstore.service.LichSuChuyenKhoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LichSuChuyenKhoanServiceImpl implements LichSuChuyenKhoanService {

	@Autowired
	private LichSuChuyenKhoanRepository repo;

	@Override
	public List<LichSuChuyenKhoanEntity> findAll() {
		return repo.findAll();
	}

	@Override
	public LichSuChuyenKhoanEntity findById(Long id) {
		return repo.findById(id).orElse(null);
	}

	@Override
	public LichSuChuyenKhoanEntity save(LichSuChuyenKhoanEntity entity) {
		return repo.save(entity);
	}

	@Override
	public LichSuChuyenKhoanEntity update(Long id, LichSuChuyenKhoanEntity entity) {
		LichSuChuyenKhoanEntity old = findById(id);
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
