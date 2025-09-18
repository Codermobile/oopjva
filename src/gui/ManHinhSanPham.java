package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import models.SanPham;
import models.QuanAo;
import models.PhuKien;
import dao.TruyCapDuLieu;

public class ManHinhSanPham extends JPanel {
    private List<SanPham> danhSachSanPham;
    private TruyCapDuLieu truyCapDuLieu;
    private JTable tableProducts;
    private DefaultTableModel tableModel;

    public ManHinhSanPham(List<SanPham> danhSachSanPham, TruyCapDuLieu truyCapDuLieu) {
        this.danhSachSanPham = danhSachSanPham;
        this.truyCapDuLieu = truyCapDuLieu;
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        initUI();
    }

    private void initUI() {
        // Panel tiêu đề
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        
        JLabel titleLabel = new JLabel("QUẢN LÝ SẢN PHẨM", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        
        add(headerPanel, BorderLayout.NORTH);

        // Bảng sản phẩm
        String[] columns = {"Mã SP", "Tên SP", "Thương hiệu", "Giá", "Số lượng", "Danh mục", "Chi tiết"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tableProducts = new JTable(tableModel);
        tableProducts.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tableProducts.setRowHeight(25);
        
        JScrollPane scrollPane = new JScrollPane(tableProducts);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Danh sách sản phẩm"));
        add(scrollPane, BorderLayout.CENTER);
        
        // Panel nút
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        JButton btnAdd = new JButton("Thêm SP");
        btnAdd.addActionListener(e -> showAddProductDialog());
        
        JButton btnEdit = new JButton("Sửa SP");
        btnEdit.addActionListener(e -> showEditProductDialog());
        
        JButton btnDelete = new JButton("Xóa SP");
        btnDelete.addActionListener(e -> deleteProduct());
        
        JButton btnRefresh = new JButton("Làm mới");
        btnRefresh.addActionListener(e -> refreshTable());
        
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnRefresh);
        
        add(buttonPanel, BorderLayout.SOUTH);
        
        refreshTable();
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (SanPham product : danhSachSanPham) {
            String details = "";
            if (product instanceof QuanAo) {
                QuanAo clothing = (QuanAo) product;
                details = "Size: " + clothing.getKichCo() + ", Màu: " + clothing.getMauSac();
            } else if (product instanceof PhuKien) {
                PhuKien accessory = (PhuKien) product;
                details = "Loại: " + accessory.getLoaiPhuKien();
            }
            
            tableModel.addRow(new Object[]{
                product.getMaSanPham(),
                product.getTenSanPham(),
                product.getThuongHieu(),
                String.format("%,.0f", product.getGia()) + "₫",
                product.getSoLuong(),
                product.getDanhMuc(),
                details
            });
        }
    }

    private void showAddProductDialog() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Thêm Sản Phẩm Mới");
        dialog.setSize(500, 500);
        dialog.setModal(true);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout(10, 10));
        
        JPanel mainPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Thông tin cơ bản
        mainPanel.add(new JLabel("Mã sản phẩm:*"));
        JTextField txtMaSP = new JTextField();
        mainPanel.add(txtMaSP);
        
        mainPanel.add(new JLabel("Tên sản phẩm:*"));
        JTextField txtTenSP = new JTextField();
        mainPanel.add(txtTenSP);
        
        mainPanel.add(new JLabel("Thương hiệu:*"));
        JTextField txtThuongHieu = new JTextField();
        mainPanel.add(txtThuongHieu);
        
        mainPanel.add(new JLabel("Giá bán:*"));
        JTextField txtGia = new JTextField();
        mainPanel.add(txtGia);
        
        mainPanel.add(new JLabel("Số lượng:*"));
        JTextField txtSoLuong = new JTextField();
        mainPanel.add(txtSoLuong);
        
        mainPanel.add(new JLabel("Danh mục:*"));
        JComboBox<String> cmbDanhMuc = new JComboBox<>(new String[]{"Quần áo", "Phụ kiện"});
        mainPanel.add(cmbDanhMuc);
        
        // Panel thuộc tính chi tiết
        JPanel detailPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        detailPanel.setBorder(BorderFactory.createTitledBorder("Thuộc tính chi tiết"));
        
        JLabel lblAttr1 = new JLabel("Kích cỡ:*");
        JTextField txtAttr1 = new JTextField();
        JLabel lblAttr2 = new JLabel("Màu sắc:*");
        JTextField txtAttr2 = new JTextField();
        JLabel lblAttr3 = new JLabel("Chất liệu:*");
        JTextField txtAttr3 = new JTextField();
        
        detailPanel.add(lblAttr1);
        detailPanel.add(txtAttr1);
        detailPanel.add(lblAttr2);
        detailPanel.add(txtAttr2);
        detailPanel.add(lblAttr3);
        detailPanel.add(txtAttr3);
        
        // Xử lý thay đổi danh mục
        cmbDanhMuc.addActionListener(e -> {
            String danhMuc = (String) cmbDanhMuc.getSelectedItem();
            if ("Quần áo".equals(danhMuc)) {
                lblAttr1.setText("Kích cỡ:*");
                lblAttr2.setText("Màu sắc:*");
                lblAttr3.setText("Chất liệu:*");
                txtAttr3.setVisible(true);
            } else {
                lblAttr1.setText("Loại phụ kiện:*");
                lblAttr2.setText("Chất liệu:*");
                lblAttr3.setText("");
                txtAttr3.setVisible(false);
            }
        });
        
        JButton btnSave = new JButton("Lưu");
        btnSave.addActionListener(e -> {
            if (validateProductForm(txtMaSP, txtTenSP, txtThuongHieu, txtGia, txtSoLuong)) {
                try {
                    String maSP = txtMaSP.getText().trim();
                    String tenSP = txtTenSP.getText().trim();
                    String thuongHieu = txtThuongHieu.getText().trim();
                    double gia = Double.parseDouble(txtGia.getText().trim());
                    int soLuong = Integer.parseInt(txtSoLuong.getText().trim());
                    String danhMuc = (String) cmbDanhMuc.getSelectedItem();
                    
                    // Kiểm tra trùng mã
                    if (isProductIdExists(maSP)) {
                        JOptionPane.showMessageDialog(dialog, "Mã sản phẩm đã tồn tại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    
                    SanPham newProduct;
                    if ("Quần áo".equals(danhMuc)) {
                        String kichCo = txtAttr1.getText().trim();
                        String mauSac = txtAttr2.getText().trim();
                        String chatLieu = txtAttr3.getText().trim();
                        
                        if (kichCo.isEmpty() || mauSac.isEmpty() || chatLieu.isEmpty()) {
                            JOptionPane.showMessageDialog(dialog, "Vui lòng nhập đầy đủ thông tin quần áo!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        
                        newProduct = new QuanAo(maSP, tenSP, thuongHieu, gia, soLuong, danhMuc, kichCo, mauSac, chatLieu);
                    } else {
                        String loaiPhuKien = txtAttr1.getText().trim();
                        String chatLieu = txtAttr2.getText().trim();
                        
                        if (loaiPhuKien.isEmpty() || chatLieu.isEmpty()) {
                            JOptionPane.showMessageDialog(dialog, "Vui lòng nhập đầy đủ thông tin phụ kiện!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        
                        newProduct = new PhuKien(maSP, tenSP, thuongHieu, gia, soLuong, danhMuc, loaiPhuKien, chatLieu);
                    }
                    
                    danhSachSanPham.add(newProduct);
                    truyCapDuLieu.luuDanhSachSanPham(danhSachSanPham);
                    refreshTable();
                    
                    JOptionPane.showMessageDialog(dialog, "Thêm sản phẩm thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                    
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Vui lòng nhập số hợp lệ cho giá và số lượng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(btnSave);
        
        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.add(mainPanel, BorderLayout.NORTH);
        contentPanel.add(detailPanel, BorderLayout.CENTER);
        contentPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.add(contentPanel);
        dialog.setVisible(true);
    }

    private boolean validateProductForm(JTextField ma, JTextField ten, JTextField thuongHieu, 
                                      JTextField gia, JTextField soLuong) {
        if (ma.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mã sản phẩm!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (ten.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên sản phẩm!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (thuongHieu.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập thương hiệu!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (gia.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập giá bán!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (soLuong.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số lượng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        try {
            double price = Double.parseDouble(gia.getText().trim());
            if (price <= 0) {
                JOptionPane.showMessageDialog(this, "Giá bán phải lớn hơn 0!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Giá bán phải là số hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        try {
            int quantity = Integer.parseInt(soLuong.getText().trim());
            if (quantity < 0) {
                JOptionPane.showMessageDialog(this, "Số lượng không được âm!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Số lượng phải là số nguyên hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }

    private boolean isProductIdExists(String maSP) {
        return danhSachSanPham.stream().anyMatch(sp -> sp.getMaSanPham().equals(maSP));
    }

    private void showEditProductDialog() {
        int selectedRow = tableProducts.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm để sửa", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String productId = (String) tableModel.getValueAt(selectedRow, 0);
        SanPham product = danhSachSanPham.stream()
                .filter(sp -> sp.getMaSanPham().equals(productId))
                .findFirst()
                .orElse(null);
        
        if (product != null) {
            JOptionPane.showMessageDialog(this, 
                "Chức năng sửa sản phẩm sẽ được cập nhật trong phiên bản tiếp theo!\n" +
                "Sản phẩm được chọn: " + product.getTenSanPham(), 
                "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void deleteProduct() {
        int selectedRow = tableProducts.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm để xóa", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String productId = (String) tableModel.getValueAt(selectedRow, 0);
        String productName = (String) tableModel.getValueAt(selectedRow, 1);
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc chắn muốn xóa sản phẩm:\n" + productName + " (" + productId + ")?", 
            "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            danhSachSanPham.removeIf(sp -> sp.getMaSanPham().equals(productId));
            truyCapDuLieu.luuDanhSachSanPham(danhSachSanPham);
            refreshTable();
            JOptionPane.showMessageDialog(this, "Xóa sản phẩm thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void refreshData(List<SanPham> danhSachSanPham) {
        this.danhSachSanPham = danhSachSanPham;
        refreshTable();
    }
}