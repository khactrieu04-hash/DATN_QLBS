package com.bookstore.service;

import com.bookstore.entity.NhaCungCapEntity;
import java.util.List;

public interface NhaCungCapService {
	List<NhaCungCapEntity> findAll();

	NhaCungCapEntity findById(Long id);

	NhaCungCapEntity save(NhaCungCapEntity entity);

	NhaCungCapEntity update(Long id, NhaCungCapEntity entity);

	void delete(Long id);
}
