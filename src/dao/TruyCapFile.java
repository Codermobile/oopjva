package dao;

import models.SanPham;
import models.KhachHang;
import java.util.List;
import java.io.*;

public class TruyCapFile implements TruyCapDuLieu {
    private static final String FILE_SAN_PHAM = "data/sanpham.dat";
    private static final String FILE_KHACH_HANG = "data/khachhang.dat";

    @Override
    public void luuDanhSachSanPham(List<SanPham> danhSachSanPham) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_SAN_PHAM))) {
            oos.writeObject(danhSachSanPham);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<SanPham> taiDanhSachSanPham() {
        try {
            File file = new File(FILE_SAN_PHAM);
            if (!file.exists()) return new java.util.ArrayList<>();
            
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_SAN_PHAM))) {
                return (List<SanPham>) ois.readObject();
            }
        } catch (IOException | ClassNotFoundException e) {
            return new java.util.ArrayList<>();
        }
    }

    @Override
    public void luuDanhSachKhachHang(List<KhachHang> danhSachKhachHang) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_KHACH_HANG))) {
            oos.writeObject(danhSachKhachHang);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<KhachHang> taiDanhSachKhachHang() {
        try {
            File file = new File(FILE_KHACH_HANG);
            if (!file.exists()) return new java.util.ArrayList<>();
            
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_KHACH_HANG))) {
                return (List<KhachHang>) ois.readObject();
            }
        } catch (IOException | ClassNotFoundException e) {
            return new java.util.ArrayList<>();
        }
    }
}