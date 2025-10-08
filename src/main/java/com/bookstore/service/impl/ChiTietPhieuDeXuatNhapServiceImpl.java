package com.bookstore.service.impl;

import com.bookstore.entity.ChiTietPhieuDeXuatNhapEntity;
import com.bookstore.repository.ChiTietPhieuDeXuatNhapRepository;
import com.bookstore.service.ChiTietPhieuDeXuatNhapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ChiTietPhieuDeXuatNhapServiceImpl implements ChiTietPhieuDeXuatNhapService {

	@Autowired
	private ChiTietPhieuDeXuatNhapRepository repo;

	@Override
	public List<ChiTietPhieuDeXuatNhapEntity> findAll() {
		return repo.findAll();
	}

	@Override
	public ChiTietPhieuDeXuatNhapEntity findById(Long id) {
		return repo.findById(id).orElse(null);
	}

	@Override
	public ChiTietPhieuDeXuatNhapEntity save(ChiTietPhieuDeXuatNhapEntity entity) {
		return repo.save(entity);
	}

	@Override
	public ChiTietPhieuDeXuatNhapEntity update(Long id, ChiTietPhieuDeXuatNhapEntity entity) {
		ChiTietPhieuDeXuatNhapEntity old = findById(id);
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
