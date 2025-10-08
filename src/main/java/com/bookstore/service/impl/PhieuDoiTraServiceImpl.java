package com.bookstore.service.impl;

import com.bookstore.entity.PhieuDoiTraEntity;
import com.bookstore.entity.HoaDonEntity;
import com.bookstore.repository.PhieuDoiTraRepository;
import com.bookstore.repository.HoaDonRepository;
import com.bookstore.service.PhieuDoiTraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PhieuDoiTraServiceImpl implements PhieuDoiTraService {

    @Autowired
    private PhieuDoiTraRepository repo;

    @Autowired
    private HoaDonRepository hoaDonRepository;

    @Override
    public List<PhieuDoiTraEntity> findAll() {
        return repo.findAll();
    }

    @Override
    public PhieuDoiTraEntity findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public PhieuDoiTraEntity save(PhieuDoiTraEntity entity) {

        if (entity.getHoaDon() != null) {
            HoaDonEntity hd = null;
            if (entity.getHoaDon().getId() != null) {
                hd = hoaDonRepository.findById(entity.getHoaDon().getId())
                        .orElseThrow(() -> new RuntimeException("❌ Hóa đơn không tồn tại!"));
            } else if (entity.getHoaDon().getMaHD() != null) {
                hd = hoaDonRepository.findByMaHD(entity.getHoaDon().getMaHD());
                if (hd == null) throw new RuntimeException("❌ Không tìm thấy hóa đơn với mã " + entity.getHoaDon().getMaHD());
            }
            entity.setHoaDon(hd);
        }

        return repo.save(entity);
    }

    @Override
    public PhieuDoiTraEntity update(Long id, PhieuDoiTraEntity entity) {
        PhieuDoiTraEntity old = findById(id);
        if (old == null)
            throw new RuntimeException("❌ Phiếu đổi trả không tồn tại!");

        old.setMaPDT(entity.getMaPDT());
        old.setLyDo(entity.getLyDo());
        old.setTrangThai(entity.getTrangThai());

        if (entity.getHoaDon() != null) {
            HoaDonEntity hd = null;
            if (entity.getHoaDon().getId() != null) {
                hd = hoaDonRepository.findById(entity.getHoaDon().getId())
                        .orElseThrow(() -> new RuntimeException("❌ Hóa đơn không tồn tại!"));
            } else if (entity.getHoaDon().getMaHD() != null) {
                hd = hoaDonRepository.findByMaHD(entity.getHoaDon().getMaHD());
                if (hd == null) throw new RuntimeException("❌ Không tìm thấy hóa đơn với mã " + entity.getHoaDon().getMaHD());
            }
            old.setHoaDon(hd);
        }

        return repo.save(old);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
