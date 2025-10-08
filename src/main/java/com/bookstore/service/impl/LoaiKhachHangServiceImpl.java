package com.bookstore.service.impl;

import com.bookstore.entity.LoaiKhachHangEntity;
import com.bookstore.repository.LoaiKhachHangRepository;
import com.bookstore.service.LoaiKhachHangService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LoaiKhachHangServiceImpl implements LoaiKhachHangService {

	@Autowired
	private LoaiKhachHangRepository repo;

	@Override
	public List<LoaiKhachHangEntity> findAll() {
		return repo.findAll();
	}

	@Override
	public LoaiKhachHangEntity findById(Long id) {
		return repo.findById(id).orElse(null);
	}

	@Override
	public LoaiKhachHangEntity save(LoaiKhachHangEntity entity) {
		return repo.save(entity);
	}

	@Override
	public LoaiKhachHangEntity update(Long id, LoaiKhachHangEntity entity) {
		LoaiKhachHangEntity old = findById(id);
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
