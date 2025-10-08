package com.bookstore.service.impl;

import com.bookstore.entity.YeuThichEntity;
import com.bookstore.repository.YeuThichRepository;
import com.bookstore.service.YeuThichService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class YeuThichServiceImpl implements YeuThichService {

	@Autowired
	private YeuThichRepository repo;

	@Override
	public List<YeuThichEntity> findAll() {
		return repo.findAll();
	}

	@Override
	public YeuThichEntity findById(Long id) {
		return repo.findById(id).orElse(null);
	}

	@Override
	public YeuThichEntity save(YeuThichEntity entity) {
		return repo.save(entity);
	}

	@Override
	public YeuThichEntity update(Long id, YeuThichEntity entity) {
		YeuThichEntity old = findById(id);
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
