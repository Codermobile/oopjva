package models;

public class PhuKien extends SanPham {
    private String loaiPhuKien;
    private String chatLieu;

    public PhuKien(String maSanPham, String tenSanPham, String thuongHieu, 
                  double gia, int soLuong, String danhMuc, 
                  String loaiPhuKien, String chatLieu) {
        super(maSanPham, tenSanPham, thuongHieu, gia, soLuong, danhMuc);
        this.loaiPhuKien = loaiPhuKien;
        this.chatLieu = chatLieu;
    }

    public String getLoaiPhuKien() { return loaiPhuKien; }
    public void setLoaiPhuKien(String loaiPhuKien) { this.loaiPhuKien = loaiPhuKien; }
    
    public String getChatLieu() { return chatLieu; }
    public void setChatLieu(String chatLieu) { this.chatLieu = chatLieu; }

    @Override
    public String getMoTa() {
        return "Phụ kiện: " + tenSanPham + ", Loại: " + loaiPhuKien;
    }
}