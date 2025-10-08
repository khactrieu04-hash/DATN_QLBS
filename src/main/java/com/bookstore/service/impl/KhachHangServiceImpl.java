package com.bookstore.service.impl;

import com.bookstore.entity.KhachHangEntity;
import com.bookstore.repository.KhachHangRepository;
import com.bookstore.service.KhachHangService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class KhachHangServiceImpl implements KhachHangService {

	@Autowired
	private KhachHangRepository repo;

	@Override
	public List<KhachHangEntity> findAll() {
		return repo.findAll();
	}

	@Override
	public KhachHangEntity findById(Long id) {
		return repo.findById(id).orElse(null);
	}

	@Override
	public KhachHangEntity save(KhachHangEntity entity) {
		return repo.save(entity);
	}

	@Override
	public KhachHangEntity update(Long id, KhachHangEntity entity) {
		KhachHangEntity old = findById(id);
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
