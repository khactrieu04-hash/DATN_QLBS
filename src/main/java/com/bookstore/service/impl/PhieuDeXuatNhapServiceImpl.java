package com.bookstore.service.impl;

import com.bookstore.entity.PhieuDeXuatNhapEntity;
import com.bookstore.repository.PhieuDeXuatNhapRepository;
import com.bookstore.service.PhieuDeXuatNhapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PhieuDeXuatNhapServiceImpl implements PhieuDeXuatNhapService {

	@Autowired
	private PhieuDeXuatNhapRepository repo;

	@Override
	public List<PhieuDeXuatNhapEntity> findAll() {
		return repo.findAll();
	}

	@Override
	public PhieuDeXuatNhapEntity findById(Long id) {
		return repo.findById(id).orElse(null);
	}

	@Override
	public PhieuDeXuatNhapEntity save(PhieuDeXuatNhapEntity entity) {
		return repo.save(entity);
	}

	@Override
	public PhieuDeXuatNhapEntity update(Long id, PhieuDeXuatNhapEntity entity) {
		PhieuDeXuatNhapEntity old = findById(id);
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
