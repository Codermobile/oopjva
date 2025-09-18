package models;

import java.io.Serializable;

public abstract class SanPham implements Serializable {
    protected String maSanPham;
    protected String tenSanPham;
    protected String thuongHieu;
    protected double gia;
    protected int soLuong;
    protected String danhMuc;

    public SanPham(String maSanPham, String tenSanPham, String thuongHieu, 
                  double gia, int soLuong, String danhMuc) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this.thuongHieu = thuongHieu;
        this.gia = gia;
        this.soLuong = soLuong;
        this.danhMuc = danhMuc;
    }

    // Getter và Setter
    public String getMaSanPham() { return maSanPham; }
    public void setMaSanPham(String maSanPham) { this.maSanPham = maSanPham; }
    
    public String getTenSanPham() { return tenSanPham; }
    public void setTenSanPham(String tenSanPham) { this.tenSanPham = tenSanPham; }
    
    public String getThuongHieu() { return thuongHieu; }
    public void setThuongHieu(String thuongHieu) { this.thuongHieu = thuongHieu; }
    
    public double getGia() { return gia; }
    public void setGia(double gia) { this.gia = gia; }
    
    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }
    
    public String getDanhMuc() { return danhMuc; }
    public void setDanhMuc(String danhMuc) { this.danhMuc = danhMuc; }

    public abstract String getMoTa();
    
    @Override
    public String toString() {
        return tenSanPham + " (" + thuongHieu + ") - " + String.format("%,.0f", gia) + "₫";
    }
}