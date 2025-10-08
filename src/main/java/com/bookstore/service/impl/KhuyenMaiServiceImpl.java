package com.bookstore.service.impl;

import com.bookstore.entity.KhuyenMaiEntity;
import com.bookstore.repository.KhuyenMaiRepository;
import com.bookstore.service.KhuyenMaiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class KhuyenMaiServiceImpl implements KhuyenMaiService {

	@Autowired
	private KhuyenMaiRepository repo;

	@Override
	public List<KhuyenMaiEntity> findAll() {
		return repo.findAll();
	}

	@Override
	public KhuyenMaiEntity findById(Long id) {
		return repo.findById(id).orElse(null);
	}

	@Override
	public KhuyenMaiEntity save(KhuyenMaiEntity entity) {
		return repo.save(entity);
	}

	@Override
	public KhuyenMaiEntity update(Long id, KhuyenMaiEntity entity) {
		KhuyenMaiEntity old = findById(id);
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
