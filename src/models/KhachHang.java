package models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class KhachHang implements Serializable {
    private String maKhachHang;
    private String tenKhachHang;
    private String soDienThoai;
    private String email;
    private String diaChi;
    private List<String> lichSuMuaHang;

    public KhachHang(String maKhachHang, String tenKhachHang, String soDienThoai, 
                    String email, String diaChi) {
        this.maKhachHang = maKhachHang;
        this.tenKhachHang = tenKhachHang;
        this.soDienThoai = soDienThoai;
        this.email = email;
        this.diaChi = diaChi;
        this.lichSuMuaHang = new ArrayList<>();
    }

    // Getter và Setter
    public String getMaKhachHang() { return maKhachHang; }
    public void setMaKhachHang(String maKhachHang) { this.maKhachHang = maKhachHang; }
    
    public String getTenKhachHang() { return tenKhachHang; }
    public void setTenKhachHang(String tenKhachHang) { this.tenKhachHang = tenKhachHang; }
    
    public String getSoDienThoai() { return soDienThoai; }
    public void setSoDienThoai(String soDienThoai) { this.soDienThoai = soDienThoai; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }
    
    public List<String> getLichSuMuaHang() { return lichSuMuaHang; }
    public void themDonHang(String donHang) { lichSuMuaHang.add(donHang); }

    @Override
    public String toString() {
        return tenKhachHang + " (" + soDienThoai + ")";
    }
}