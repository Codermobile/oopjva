package dao;

import models.SanPham;
import models.KhachHang;
import java.util.List;

public interface TruyCapDuLieu {
    void luuDanhSachSanPham(List<SanPham> danhSachSanPham);
    List<SanPham> taiDanhSachSanPham();
    
    void luuDanhSachKhachHang(List<KhachHang> danhSachKhachHang);
    List<KhachHang> taiDanhSachKhachHang();
}