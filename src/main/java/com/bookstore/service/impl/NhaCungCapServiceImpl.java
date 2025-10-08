package com.bookstore.service.impl;

import com.bookstore.entity.NhaCungCapEntity;
import com.bookstore.repository.NhaCungCapRepository;
import com.bookstore.service.NhaCungCapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NhaCungCapServiceImpl implements NhaCungCapService {

	@Autowired
	private NhaCungCapRepository repo;

	@Override
	public List<NhaCungCapEntity> findAll() {
		return repo.findAll();
	}

	@Override
	public NhaCungCapEntity findById(Long id) {
		return repo.findById(id).orElse(null);
	}

	@Override
	public NhaCungCapEntity save(NhaCungCapEntity entity) {
		return repo.save(entity);
	}

	@Override
	public NhaCungCapEntity update(Long id, NhaCungCapEntity entity) {
		NhaCungCapEntity old = findById(id);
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
