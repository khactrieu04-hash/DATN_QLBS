package com.bookstore.service.impl;

import com.bookstore.entity.ChiTietPhieuNhapEntity;
import com.bookstore.entity.PhieuNhapEntity;
import com.bookstore.entity.SanPhamEntity;
import com.bookstore.repository.ChiTietPhieuNhapRepository;
import com.bookstore.repository.PhieuNhapRepository;
import com.bookstore.repository.SanPhamRepository;
import com.bookstore.service.ChiTietPhieuNhapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChiTietPhieuNhapServiceImpl implements ChiTietPhieuNhapService {

    @Autowired
    private ChiTietPhieuNhapRepository repo;

    @Autowired
    private PhieuNhapRepository phieuNhapRepository;

    @Autowired
    private SanPhamRepository sanPhamRepository;

    @Override
    public List<ChiTietPhieuNhapEntity> findAll() {
        return repo.findAll();
    }

    @Override
    public ChiTietPhieuNhapEntity findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public ChiTietPhieuNhapEntity save(ChiTietPhieuNhapEntity entity) {
        // Kiểm tra Phiếu Nhập
        if (entity.getPhieuNhap() != null) {
            PhieuNhapEntity pn = null;

            if (entity.getPhieuNhap().getId() != null) {
                pn = phieuNhapRepository.findById(entity.getPhieuNhap().getId())
                        .orElseThrow(() -> new RuntimeException("❌ Phiếu nhập không tồn tại!"));
            } else if (entity.getPhieuNhap().getMaPN() != null) {
                pn = phieuNhapRepository.findByMaPN(entity.getPhieuNhap().getMaPN());
                if (pn == null) throw new RuntimeException("❌ Không tìm thấy phiếu nhập mã " + entity.getPhieuNhap().getMaPN());
            }
            entity.setPhieuNhap(pn);
        }

        // Kiểm tra Sản Phẩm
        if (entity.getSanPham() != null) {
            SanPhamEntity sp = null;

            if (entity.getSanPham().getId() != null) {
                sp = sanPhamRepository.findById(entity.getSanPham().getId())
                        .orElseThrow(() -> new RuntimeException("❌ Sản phẩm không tồn tại!"));
            } else if (entity.getSanPham().getMaSP() != null) {
                sp = sanPhamRepository.findByMaSP(entity.getSanPham().getMaSP());
                if (sp == null) throw new RuntimeException("❌ Không tìm thấy sản phẩm mã " + entity.getSanPham().getMaSP());
            }
            entity.setSanPham(sp);
        }

        return repo.save(entity);
    }

    @Override
    public ChiTietPhieuNhapEntity update(Long id, ChiTietPhieuNhapEntity entity) {
        ChiTietPhieuNhapEntity old = findById(id);
        if (old == null) throw new RuntimeException("❌ Chi tiết phiếu nhập không tồn tại!");

        old.setGiaNhap(entity.getGiaNhap());
        old.setSoLuong(entity.getSoLuong());
        old.setTongTien(entity.getTongTien());

        // Gán lại Phiếu Nhập & Sản Phẩm
        if (entity.getPhieuNhap() != null) {
            PhieuNhapEntity pn = phieuNhapRepository.findByMaPN(entity.getPhieuNhap().getMaPN());
            old.setPhieuNhap(pn);
        }

        if (entity.getSanPham() != null) {
            SanPhamEntity sp = sanPhamRepository.findByMaSP(entity.getSanPham().getMaSP());
            old.setSanPham(sp);
        }

        return repo.save(old);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
