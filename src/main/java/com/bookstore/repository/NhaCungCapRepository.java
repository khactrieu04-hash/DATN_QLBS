package com.bookstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bookstore.entity.NhaCungCapEntity;

@Repository
public interface NhaCungCapRepository extends JpaRepository<NhaCungCapEntity, Long> {
	NhaCungCapEntity findByMaNCC(String maNCC);
}
