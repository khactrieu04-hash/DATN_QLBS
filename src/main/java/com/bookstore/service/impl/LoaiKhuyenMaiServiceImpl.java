package com.bookstore.service.impl;

import com.bookstore.entity.LoaiKhuyenMaiEntity;
import com.bookstore.repository.LoaiKhuyenMaiRepository;
import com.bookstore.service.LoaiKhuyenMaiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LoaiKhuyenMaiServiceImpl implements LoaiKhuyenMaiService {

	@Autowired
	private LoaiKhuyenMaiRepository repo;

	@Override
	public List<LoaiKhuyenMaiEntity> findAll() {
		return repo.findAll();
	}

	@Override
	public LoaiKhuyenMaiEntity findById(Long id) {
		return repo.findById(id).orElse(null);
	}

	@Override
	public LoaiKhuyenMaiEntity save(LoaiKhuyenMaiEntity entity) {
		return repo.save(entity);
	}

	@Override
	public LoaiKhuyenMaiEntity update(Long id, LoaiKhuyenMaiEntity entity) {
		LoaiKhuyenMaiEntity old = findById(id);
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
