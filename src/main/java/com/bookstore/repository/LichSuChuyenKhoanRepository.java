package com.bookstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bookstore.entity.LichSuChuyenKhoanEntity;

@Repository
public interface LichSuChuyenKhoanRepository extends JpaRepository<LichSuChuyenKhoanEntity, Long> { }