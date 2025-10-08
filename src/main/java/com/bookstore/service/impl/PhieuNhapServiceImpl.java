package com.bookstore.service.impl;

import com.bookstore.entity.NhaCungCapEntity;
import com.bookstore.entity.PhieuNhapEntity;
import com.bookstore.repository.NhaCungCapRepository;
import com.bookstore.repository.PhieuNhapRepository;
import com.bookstore.service.PhieuNhapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PhieuNhapServiceImpl implements PhieuNhapService {

    @Autowired
    private PhieuNhapRepository repo;

    @Autowired
    private NhaCungCapRepository nhaCungCapRepository;

    @Override
    public List<PhieuNhapEntity> findAll() {
        return repo.findAll();
    }

    @Override
    public PhieuNhapEntity findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public PhieuNhapEntity save(PhieuNhapEntity entity) {

        // Kiểm tra NhaCungCap
        if (entity.getNhaCungCap() != null) {
            NhaCungCapEntity ncc = null;
            if (entity.getNhaCungCap().getId() != null) {
                ncc = nhaCungCapRepository.findById(entity.getNhaCungCap().getId())
                        .orElseThrow(() -> new RuntimeException("❌ Nhà cung cấp không tồn tại!"));
            } else if (entity.getNhaCungCap().getMaNCC() != null) {
                ncc = nhaCungCapRepository.findByMaNCC(entity.getNhaCungCap().getMaNCC());
                if (ncc == null) throw new RuntimeException("❌ Không tìm thấy nhà cung cấp với mã " + entity.getNhaCungCap().getMaNCC());
            }
            entity.setNhaCungCap(ncc);
        }

        return repo.save(entity);
    }

    @Override
    public PhieuNhapEntity update(Long id, PhieuNhapEntity entity) {
        PhieuNhapEntity old = findById(id);
        if (old == null)
            throw new RuntimeException("❌ Phiếu nhập không tồn tại!");

        old.setMaPN(entity.getMaPN());
        old.setMoTa(entity.getMoTa());
        old.setChietKhau(entity.getChietKhau());
        old.setTongTien(entity.getTongTien());

        if (entity.getNhaCungCap() != null) {
            NhaCungCapEntity ncc = null;
            if (entity.getNhaCungCap().getId() != null) {
                ncc = nhaCungCapRepository.findById(entity.getNhaCungCap().getId())
                        .orElseThrow(() -> new RuntimeException("❌ Nhà cung cấp không tồn tại!"));
            } else if (entity.getNhaCungCap().getMaNCC() != null) {
                ncc = nhaCungCapRepository.findByMaNCC(entity.getNhaCungCap().getMaNCC());
                if (ncc == null) throw new RuntimeException("❌ Không tìm thấy nhà cung cấp với mã " + entity.getNhaCungCap().getMaNCC());
            }
            old.setNhaCungCap(ncc);
        }

        return repo.save(old);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
