package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import models.SanPham;
import models.KhachHang;

public class ManHinhThongKe extends JPanel {
    private List<SanPham> danhSachSanPham;
    private List<KhachHang> danhSachKhachHang;
    
    private JLabel lblTongSanPham, lblTongKhachHang, lblTongDoanhThu, lblSanPhamSapHet;
    private JLabel lblTongDonHang, lblDoanhThuTrungBinh, lblKhachHangVIP, lblSanPhamHot;
    private JTable tableTopProducts;
    private JTable tableTopCustomers;

    public ManHinhThongKe(List<SanPham> danhSachSanPham, List<KhachHang> danhSachKhachHang) {
        this.danhSachSanPham = danhSachSanPham;
        this.danhSachKhachHang = danhSachKhachHang;
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        initUI();
        updateStatistics();
    }

    private void initUI() {
        // Panel tiêu đề
        JPanel panelTieuDe = new JPanel();
        panelTieuDe.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 10));
        
        JLabel lblTieuDe = new JLabel("📊 THỐNG KÊ & BÁO CÁO", JLabel.CENTER);
        lblTieuDe.setFont(new Font("Arial", Font.BOLD, 20));
        lblTieuDe.setForeground(new Color(0, 102, 204));
        panelTieuDe.add(lblTieuDe);
        
        add(panelTieuDe, BorderLayout.NORTH);
        
        // Panel chính với tabbed pane
        JTabbedPane tabbedPane = new JTabbedPane();
        
        // Tab 1: Tổng quan
        tabbedPane.addTab("📈 Tổng quan", createOverviewPanel());
        
        // Tab 2: Sản phẩm
        tabbedPane.addTab("📦 Sản phẩm", createProductsPanel());
        
        // Tab 3: Khách hàng
        tabbedPane.addTab("👥 Khách hàng", createCustomersPanel());
        
        add(tabbedPane, BorderLayout.CENTER);
        
        // Panel nút làm mới
        JPanel panelNut = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton nutLamMoi = new JButton("🔄 Làm mới");
        nutLamMoi.addActionListener(e -> updateStatistics());
        panelNut.add(nutLamMoi);
        
        add(panelNut, BorderLayout.SOUTH);
    }

    private JPanel createOverviewPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 4, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        lblTongSanPham = createStatCard("Tổng sản phẩm", "0", new Color(41, 128, 185));
        lblTongKhachHang = createStatCard("Tổng khách hàng", "0", new Color(39, 174, 96));
        lblTongDoanhThu = createStatCard("Tổng doanh thu", "0₫", new Color(231, 76, 60));
        lblSanPhamSapHet = createStatCard("SP sắp hết", "0", new Color(243, 156, 18));
        
        lblTongDonHang = createStatCard("Tổng đơn hàng", "0", new Color(155, 89, 182));
        lblDoanhThuTrungBinh = createStatCard("Đơn giá TB", "0₫", new Color(241, 196, 15));
        lblKhachHangVIP = createStatCard("KH thân thiết", "0", new Color(230, 126, 34));
        lblSanPhamHot = createStatCard("SP bán chạy", "0", new Color(52, 152, 219));
        
        panel.add(lblTongSanPham);
        panel.add(lblTongKhachHang);
        panel.add(lblTongDoanhThu);
        panel.add(lblSanPhamSapHet);
        panel.add(lblTongDonHang);
        panel.add(lblDoanhThuTrungBinh);
        panel.add(lblKhachHangVIP);
        panel.add(lblSanPhamHot);
        
        return panel;
    }

    private JPanel createProductsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Sản phẩm bán chạy
        JPanel topProductsPanel = new JPanel(new BorderLayout());
        topProductsPanel.setBorder(BorderFactory.createTitledBorder("🔥 Top 5 sản phẩm bán chạy"));
        
        String[] columns = {"Mã SP", "Tên SP", "Đã bán", "Doanh thu", "Tồn kho"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        tableTopProducts = new JTable(model);
        tableTopProducts.setRowHeight(25);
        
        JScrollPane scrollPane = new JScrollPane(tableTopProducts);
        topProductsPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Sản phẩm sắp hết
        JPanel lowStockPanel = new JPanel(new BorderLayout());
        lowStockPanel.setBorder(BorderFactory.createTitledBorder("⚠️ Sản phẩm sắp hết hàng"));
        
        JTextArea lowStockArea = new JTextArea();
        lowStockArea.setEditable(false);
        lowStockArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane lowStockScroll = new JScrollPane(lowStockArea);
        lowStockPanel.add(lowStockScroll, BorderLayout.CENTER);
        
        // Cập nhật dữ liệu
        updateProductsData(model, lowStockArea);
        
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, topProductsPanel, lowStockPanel);
        splitPane.setResizeWeight(0.6);
        
        panel.add(splitPane, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createCustomersPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Top khách hàng
        JPanel topCustomersPanel = new JPanel(new BorderLayout());
        topCustomersPanel.setBorder(BorderFactory.createTitledBorder("⭐ Top 5 khách hàng thân thiết"));
        
        String[] columns = {"Mã KH", "Tên KH", "Số đơn", "Tổng chi tiêu", "Điện thoại"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        tableTopCustomers = new JTable(model);
        tableTopCustomers.setRowHeight(25);
        
        JScrollPane scrollPane = new JScrollPane(tableTopCustomers);
        topCustomersPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Thống kê khách hàng
        JPanel statsPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        
        JPanel customerStats = new JPanel(new BorderLayout());
        customerStats.setBorder(BorderFactory.createTitledBorder("📊 Thống kê khách hàng"));
        
        JTextArea statsArea = new JTextArea();
        statsArea.setEditable(false);
        statsArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane statsScroll = new JScrollPane(statsArea);
        customerStats.add(statsScroll, BorderLayout.CENTER);
        
        JPanel newCustomersPanel = new JPanel(new BorderLayout());
        newCustomersPanel.setBorder(BorderFactory.createTitledBorder("🆕 Khách hàng mới"));
        
        JTextArea newCustomersArea = new JTextArea();
        newCustomersArea.setEditable(false);
        newCustomersArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane newCustomersScroll = new JScrollPane(newCustomersArea);
        newCustomersPanel.add(newCustomersScroll, BorderLayout.CENTER);
        
        statsPanel.add(customerStats);
        statsPanel.add(newCustomersPanel);
        
        // Cập nhật dữ liệu
        updateCustomersData(model, statsArea, newCustomersArea);
        
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, topCustomersPanel, statsPanel);
        splitPane.setResizeWeight(0.4);
        
        panel.add(splitPane, BorderLayout.CENTER);
        return panel;
    }

    private JLabel createStatCard(String title, String value, Color color) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(color);
        panel.setForeground(Color.WHITE);
        
        JLabel lblTitle = new JLabel(title, JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.PLAIN, 14));
        lblTitle.setForeground(Color.WHITE);
        
        JLabel lblValue = new JLabel(value, JLabel.CENTER);
        lblValue.setFont(new Font("Arial", Font.BOLD, 18));
        lblValue.setForeground(Color.WHITE);
        
        panel.add(lblTitle, BorderLayout.NORTH);
        panel.add(lblValue, BorderLayout.CENTER);
        
        JLabel wrapper = new JLabel();
        wrapper.setLayout(new BorderLayout());
        wrapper.add(panel, BorderLayout.CENTER);
        
        return wrapper;
    }

    private void updateStatistics() {
        // Tính toán các thống kê
        int totalProducts = danhSachSanPham.size();
        int totalCustomers = danhSachKhachHang.size();
        
        // Tính tổng doanh thu (giả định mỗi sản phẩm đã bán 1/3 số lượng)
        double totalRevenue = danhSachSanPham.stream()
                .mapToDouble(sp -> sp.getGia() * (sp.getSoLuong() / 3))
                .sum();
        
        // Sản phẩm sắp hết (số lượng < 5)
        long lowStockProducts = danhSachSanPham.stream()
                .filter(sp -> sp.getSoLuong() < 5)
                .count();
        
        // Tổng số đơn hàng (giả định)
        int totalOrders = danhSachKhachHang.stream()
                .mapToInt(kh -> kh.getLichSuMuaHang().size())
                .sum();
        
        // Đơn giá trung bình
        double avgPrice = danhSachSanPham.stream()
                .mapToDouble(SanPham::getGia)
                .average()
                .orElse(0);
        
        // Khách hàng VIP (có từ 3 đơn trở lên)
        long vipCustomers = danhSachKhachHang.stream()
                .filter(kh -> kh.getLichSuMuaHang().size() >= 3)
                .count();
        
        // Sản phẩm hot (số lượng tồn ít - bán chạy)
        long hotProducts = danhSachSanPham.stream()
                .filter(sp -> sp.getSoLuong() < 10)
                .count();
        // Cập nhật các thẻ thống kê
        lblTongSanPham.setText("<html><div style='text-align:center;color:white;'>" + totalProducts + "</div></html>");
        lblTongKhachHang.setText("<html><div style='text-align:center;color:white;'>" + totalCustomers + "</div></html>");
        lblTongDoanhThu.setText("<html><div style='text-align:center;color:white;'>" + String.format("%,.0f", totalRevenue) + "₫</div></html>");
        lblSanPhamSapHet.setText("<html><div style='text-align:center;color:white;'>" + lowStockProducts + "</div></html>");
        lblTongDonHang.setText("<html><div style='text-align:center;color:white;'>" + totalOrders + "</div></html>");
        lblDoanhThuTrungBinh.setText("<html><div style='text-align:center;color:white;'>" + String.format("%,.0f", avgPrice) + "₫</div></html>");
        lblKhachHangVIP.setText("<html><div style='text-align:center;color:white;'>" + vipCustomers + "</div></html>");
        lblSanPhamHot.setText("<html><div style='text-align:center;color:white;'>" + hotProducts + "</div></html>");
        // Cập nhật dữ liệu cho các tab
        updateProductsData((DefaultTableModel) tableTopProducts.getModel(), null);
        updateCustomersData((DefaultTableModel) tableTopCustomers.getModel(), null, null);
    }
    private void updateProductsData(DefaultTableModel model, JTextArea lowStockArea) {
        model.setRowCount(0);
        // Giả lập dữ liệu bán hàng - sản phẩm có ít tồn kho được coi là bán chạy
        danhSachSanPham.stream()
                .sorted((p1, p2) -> Integer.compare(p1.getSoLuong(), p2.getSoLuong()))
                .limit(5)
                .forEach(sp -> {
                    int sold = (int) (sp.getSoLuong() * 2.5); // Giả định đã bán
                    double revenue = sold * sp.getGia();
                    model.addRow(new Object[]{
                        sp.getMaSanPham(),
                        sp.getTenSanPham(),
                        sold,
                        String.format("%,.0f", revenue) + "₫",
                        sp.getSoLuong()
                    });
                });
        // Hiển thị sản phẩm sắp hết nếu có text area
        if (lowStockArea != null) {
            StringBuilder lowStockText = new StringBuilder();
            danhSachSanPham.stream()
                    .filter(sp -> sp.getSoLuong() < 5)
                    .forEach(sp -> {
                        lowStockText.append(String.format("• %s (%s) - Còn %d sản phẩm\n", 
                                sp.getTenSanPham(), sp.getMaSanPham(), sp.getSoLuong()));
                    });
            
            if (lowStockText.length() == 0) {
                lowStockArea.setText("🎉 Tất cả sản phẩm đều đủ số lượng tồn kho!");
            } else {
                lowStockArea.setText(lowStockText.toString());
            }
        }
    }

    private void updateCustomersData(DefaultTableModel model, JTextArea statsArea, JTextArea newCustomersArea) {
        model.setRowCount(0);
        
        // Giả lập dữ liệu khách hàng - những người có nhiều đơn hàng nhất
        danhSachKhachHang.stream()
                .sorted((k1, k2) -> Integer.compare(k2.getLichSuMuaHang().size(), k1.getLichSuMuaHang().size()))
                .limit(5)
                .forEach(kh -> {
                    int orderCount = kh.getLichSuMuaHang().size();
                    double totalSpent = orderCount * 500000; // Giả định mỗi đơn 500k
                    model.addRow(new Object[]{
                        kh.getMaKhachHang(),
                        kh.getTenKhachHang(),
                        orderCount,
                        String.format("%,.0f", totalSpent) + "₫",
                        kh.getSoDienThoai()
                    });
                });
        
        // Hiển thị thống kê khách hàng
        if (statsArea != null) {
            int totalCustomers = danhSachKhachHang.size();
            int vipCustomers = (int) danhSachKhachHang.stream()
                    .filter(kh -> kh.getLichSuMuaHang().size() >= 3)
                    .count();
            int newCustomers = (int) danhSachKhachHang.stream()
                    .filter(kh -> kh.getLichSuMuaHang().isEmpty())
                    .count();
            
            String statsText = String.format(
                "Tổng số KH: %d\n" +
                "KH thân thiết: %d\n" +
                "KH mới: %d\n" +
                "Tỷ lệ VIP: %.1f%%\n" +
                "Đơn hàng TB: %.1f",
                totalCustomers, vipCustomers, newCustomers,
                (vipCustomers * 100.0 / totalCustomers),
                danhSachKhachHang.stream()
                        .mapToInt(kh -> kh.getLichSuMuaHang().size())
                        .average()
                        .orElse(0)
            );
            statsArea.setText(statsText);
        }
        
        // Hiển thị khách hàng mới
        if (newCustomersArea != null) {
            StringBuilder newCustomersText = new StringBuilder();
            danhSachKhachHang.stream()
                    .filter(kh -> kh.getLichSuMuaHang().isEmpty())
                    .limit(10)
                    .forEach(kh -> {
                        newCustomersText.append(String.format("• %s (%s) - %s\n", 
                                kh.getTenKhachHang(), kh.getMaKhachHang(), kh.getSoDienThoai()));
                    });
            
            if (newCustomersText.length() == 0) {
                newCustomersArea.setText("📋 Không có khách hàng mới");
            } else {
                newCustomersArea.setText(newCustomersText.toString());
            }
        }
    }

    public void refreshData(List<SanPham> danhSachSanPham, List<KhachHang> danhSachKhachHang) {
        this.danhSachSanPham = danhSachSanPham;
        this.danhSachKhachHang = danhSachKhachHang;
        updateStatistics();
    }
}