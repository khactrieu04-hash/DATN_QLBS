package com.bookstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bookstore.entity.GioHangEntity;

@Repository
public interface GioHangRepository extends JpaRepository<GioHangEntity, Long> {

}
