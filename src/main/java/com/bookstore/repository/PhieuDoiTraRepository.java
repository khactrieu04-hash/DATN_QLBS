package com.bookstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bookstore.entity.PhieuDoiTraEntity;

@Repository
public interface PhieuDoiTraRepository extends JpaRepository<PhieuDoiTraEntity, Long> {

}
