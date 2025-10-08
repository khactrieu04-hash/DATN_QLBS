package com.bookstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bookstore.entity.ChiTietPhieuDeXuatNhapEntity;

@Repository
public interface ChiTietPhieuDeXuatNhapRepository extends JpaRepository<ChiTietPhieuDeXuatNhapEntity, Long> {

}
