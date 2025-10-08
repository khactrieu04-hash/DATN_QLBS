package com.bookstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bookstore.entity.ChiTietHoaDonEntity;

@Repository 
public interface ChiTietHoaDonRepository extends JpaRepository<ChiTietHoaDonEntity, Long> {

}
