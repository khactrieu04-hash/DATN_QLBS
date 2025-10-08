package com.bookstore.service.impl;

import com.bookstore.entity.LichSuGiaEntity;
import com.bookstore.repository.LichSuGiaRepository;
import com.bookstore.service.LichSuGiaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LichSuGiaServiceImpl implements LichSuGiaService {

    @Autowired
    private LichSuGiaRepository repo;

    @Override
    public List<LichSuGiaEntity> findAll() {
        return repo.findAll();
    }

    @Override
    public LichSuGiaEntity findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public LichSuGiaEntity save(LichSuGiaEntity entity) {
        return repo.save(entity);
    }

    @Override
    public LichSuGiaEntity update(Long id, LichSuGiaEntity entity) {
        LichSuGiaEntity old = findById(id);
        if (old == null) return null;
        entity.setId(id);
        return repo.save(entity);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
