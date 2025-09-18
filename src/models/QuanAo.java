package models;

public class QuanAo extends SanPham {
    private String kichCo;
    private String mauSac;
    private String chatLieu;

    public QuanAo(String maSanPham, String tenSanPham, String thuongHieu, 
                 double gia, int soLuong, String danhMuc, 
                 String kichCo, String mauSac, String chatLieu) {
        super(maSanPham, tenSanPham, thuongHieu, gia, soLuong, danhMuc);
        this.kichCo = kichCo;
        this.mauSac = mauSac;
        this.chatLieu = chatLieu;
    }

    public String getKichCo() { return kichCo; }
    public void setKichCo(String kichCo) { this.kichCo = kichCo; }
    
    public String getMauSac() { return mauSac; }
    public void setMauSac(String mauSac) { this.mauSac = mauSac; }
    
    public String getChatLieu() { return chatLieu; }
    public void setChatLieu(String chatLieu) { this.chatLieu = chatLieu; }

    @Override
    public String getMoTa() {
        return "Quần áo: " + tenSanPham + ", Size: " + kichCo + ", Màu: " + mauSac;
    }
}