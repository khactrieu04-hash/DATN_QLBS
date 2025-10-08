package com.bookstore.service.impl;

import com.bookstore.entity.LoaiSanPhamEntity;
import com.bookstore.repository.LoaiSanPhamRepository;
import com.bookstore.service.LoaiSanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LoaiSanPhamServiceImpl implements LoaiSanPhamService {

	@Autowired
	private LoaiSanPhamRepository repo;

	@Override
	public List<LoaiSanPhamEntity> findAll() {
		return repo.findAll();
	}

	@Override
	public LoaiSanPhamEntity findById(Long id) {
		return repo.findById(id).orElse(null);
	}

	@Override
	public LoaiSanPhamEntity save(LoaiSanPhamEntity entity) {
		return repo.save(entity);
	}

	@Override
	public LoaiSanPhamEntity update(Long id, LoaiSanPhamEntity entity) {
		LoaiSanPhamEntity old = findById(id);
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
