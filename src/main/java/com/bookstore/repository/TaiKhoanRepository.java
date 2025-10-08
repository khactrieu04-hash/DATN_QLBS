package com.bookstore.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bookstore.entity.TaiKhoanEntity;

@Repository
public interface  TaiKhoanRepository extends JpaRepository<TaiKhoanEntity, Long> {
	Optional<TaiKhoanEntity> findByTenDangNhap(String tenDangNhap);
}
