package gui;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import models.SanPham;
import models.KhachHang;
import dao.TruyCapDuLieu;
import dao.TruyCapFile;

public class ManHinhChinh extends JFrame {
    private TruyCapDuLieu truyCapDuLieu;
    private List<SanPham> danhSachSanPham;
    private List<KhachHang> danhSachKhachHang;
    
    private JTabbedPane tabbedPane;
    private ManHinhThongKe manHinhThongKe;
    private ManHinhSanPham manHinhSanPham;
    private ManHinhKhachHang manHinhKhachHang;
    private ManHinhBanHang manHinhBanHang;

    public ManHinhChinh() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        truyCapDuLieu = new TruyCapFile();
        taiDuLieu();
        
        khoiTaoGiaoDien();
        cauHinhCuaSo();
    }

    private void taiDuLieu() {
        danhSachSanPham = truyCapDuLieu.taiDanhSachSanPham();
        danhSachKhachHang = truyCapDuLieu.taiDanhSachKhachHang();
    }

    private void khoiTaoGiaoDien() {
        setTitle("Hệ Thống Quản Lý Cửa Hàng Thời Trang");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);
        
        // Tạo các tab
        tabbedPane = new JTabbedPane();
        
        manHinhThongKe = new ManHinhThongKe(danhSachSanPham, danhSachKhachHang);
        manHinhSanPham = new ManHinhSanPham(danhSachSanPham, truyCapDuLieu);
        manHinhKhachHang = new ManHinhKhachHang(danhSachKhachHang, truyCapDuLieu);
        manHinhBanHang = new ManHinhBanHang(danhSachSanPham, danhSachKhachHang, truyCapDuLieu);
        
        tabbedPane.addTab("Thống Kê", manHinhThongKe);
        tabbedPane.addTab("Sản Phẩm", manHinhSanPham);
        tabbedPane.addTab("Khách Hàng", manHinhKhachHang);
        tabbedPane.addTab("Bán Hàng", manHinhBanHang);
        
        add(tabbedPane);
    }

    private void cauHinhCuaSo() {
        setJMenuBar(taoThanhMenu());
        setVisible(true);
    }

    private JMenuBar taoThanhMenu() {
        JMenuBar menuBar = new JMenuBar();
        
        JMenu fileMenu = new JMenu("Tệp");
        JMenuItem exitItem = new JMenuItem("Thoát");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
        
        JMenu helpMenu = new JMenu("Trợ giúp");
        JMenuItem aboutItem = new JMenuItem("Giới thiệu");
        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(this, 
            "Hệ Thống Quản Lý Cửa Hàng Thời Trang\nVersion 4.0", "About", JOptionPane.INFORMATION_MESSAGE));
        helpMenu.add(aboutItem);
        
        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        
        return menuBar;
    }

    public void refreshData() {
        taiDuLieu();
        manHinhThongKe.refreshData(danhSachSanPham, danhSachKhachHang);
        manHinhSanPham.refreshData(danhSachSanPham);
        manHinhKhachHang.refreshData(danhSachKhachHang);
        manHinhBanHang.refreshData(danhSachSanPham, danhSachKhachHang);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ManHinhChinh();
        });
    }
}