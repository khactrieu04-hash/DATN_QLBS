package com.bookstore.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookstore.entity.PhieuKiemKhoEntity;
import com.bookstore.repository.PhieuKiemKhoRepository;
import com.bookstore.service.PhieuKiemKhoService;

@Service
public class PhieuKiemKhoServiceImpl implements PhieuKiemKhoService {

	@Autowired
	private PhieuKiemKhoRepository repo;
	
	@Override
	public List<PhieuKiemKhoEntity> findAll() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public PhieuKiemKhoEntity findById(Long id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}

	@Override
	public PhieuKiemKhoEntity save(PhieuKiemKhoEntity entity) {
		// TODO Auto-generated method stub
		return repo.save(entity);
	}

	@Override
	public PhieuKiemKhoEntity update(Long id, PhieuKiemKhoEntity entity) {
		// TODO Auto-generated method stub
		PhieuKiemKhoEntity old = findById(id);
		if(old ==null) {
			return null;
		}
		entity.setId(id);
		return repo.save(entity);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		repo.deleteById(id);
	}

}
