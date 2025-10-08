package com.bookstore.service.impl;

import com.bookstore.entity.ChiTietHoaDonEntity;
import com.bookstore.entity.HoaDonEntity;
import com.bookstore.entity.SanPhamEntity;
import com.bookstore.repository.ChiTietHoaDonRepository;
import com.bookstore.repository.HoaDonRepository;
import com.bookstore.repository.SanPhamRepository;
import com.bookstore.service.ChiTietHoaDonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChiTietHoaDonServiceImpl implements ChiTietHoaDonService {

    @Autowired
    private ChiTietHoaDonRepository repo;

    @Autowired
    private HoaDonRepository hoaDonRepository;

    @Autowired
    private SanPhamRepository sanPhamRepository;

    @Override
    public List<ChiTietHoaDonEntity> findAll() {
        return repo.findAll();
    }

    @Override
    public ChiTietHoaDonEntity findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public ChiTietHoaDonEntity save(ChiTietHoaDonEntity entity) {
        // ✅ kiểm tra hóa đơn hợp lệ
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

        // ✅ kiểm tra sản phẩm hợp lệ
        if (entity.getSanPham() != null) {
            SanPhamEntity sp = null;
            if (entity.getSanPham().getId() != null) {
                sp = sanPhamRepository.findById(entity.getSanPham().getId())
                        .orElseThrow(() -> new RuntimeException("❌ Sản phẩm không tồn tại!"));
            } else if (entity.getSanPham().getMaSP() != null) {
                sp = sanPhamRepository.findByMaSP(entity.getSanPham().getMaSP());
                if (sp == null) throw new RuntimeException("❌ Không tìm thấy sản phẩm với mã " + entity.getSanPham().getMaSP());
            }
            entity.setSanPham(sp);
        }

        return repo.save(entity);
    }

    // ✅ HÀM UPDATE MỚI
    @Override
    public ChiTietHoaDonEntity update(Long id, ChiTietHoaDonEntity entity) {
        ChiTietHoaDonEntity old = findById(id);
        if (old == null) {
            throw new RuntimeException("❌ Chi tiết hóa đơn không tồn tại!");
        }

        // cập nhật thông tin cơ bản
        old.setMaCTHD(entity.getMaCTHD());
        old.setSoLuong(entity.getSoLuong());
        old.setGiaBan(entity.getGiaBan());
        old.setTongTien(entity.getTongTien());

        // cập nhật hóa đơn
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

        // cập nhật sản phẩm
        if (entity.getSanPham() != null) {
            SanPhamEntity sp = null;
            if (entity.getSanPham().getId() != null) {
                sp = sanPhamRepository.findById(entity.getSanPham().getId())
                        .orElseThrow(() -> new RuntimeException("❌ Sản phẩm không tồn tại!"));
            } else if (entity.getSanPham().getMaSP() != null) {
                sp = sanPhamRepository.findByMaSP(entity.getSanPham().getMaSP());
                if (sp == null) throw new RuntimeException("❌ Không tìm thấy sản phẩm với mã " + entity.getSanPham().getMaSP());
            }
            old.setSanPham(sp);
        }

        return repo.save(old);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
