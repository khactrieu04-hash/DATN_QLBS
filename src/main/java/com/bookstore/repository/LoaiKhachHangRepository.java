package com.bookstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bookstore.entity.LoaiKhachHangEntity;

@Repository
public interface LoaiKhachHangRepository extends JpaRepository<LoaiKhachHangEntity, Long> {

}
