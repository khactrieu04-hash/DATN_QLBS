package com.bookstore.service;

import com.bookstore.entity.YeuThichEntity;
import java.util.List;

public interface YeuThichService {
	List<YeuThichEntity> findAll();

	YeuThichEntity findById(Long id);

	YeuThichEntity save(YeuThichEntity entity);

	YeuThichEntity update(Long id, YeuThichEntity entity);

	void delete(Long id);
}
