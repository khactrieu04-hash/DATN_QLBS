package com.bookstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bookstore.entity.PhieuNhapEntity;

@Repository
public interface PhieuNhapRepository extends JpaRepository<PhieuNhapEntity, Long> {
	PhieuNhapEntity findByMaPN(String maPN);
}
