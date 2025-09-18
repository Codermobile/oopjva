package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import models.KhachHang;
import dao.TruyCapDuLieu;

public class ManHinhKhachHang extends JPanel {
    private List<KhachHang> danhSachKhachHang;
    private TruyCapDuLieu truyCapDuLieu;
    private JTable tableCustomers;
    private DefaultTableModel tableModel;

    public ManHinhKhachHang(List<KhachHang> danhSachKhachHang, TruyCapDuLieu truyCapDuLieu) {
        this.danhSachKhachHang = danhSachKhachHang;
        this.truyCapDuLieu = truyCapDuLieu;
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        initUI();
    }

    private void initUI() {
        // Bảng khách hàng
        String[] columns = {"Mã KH", "Tên KH", "Số ĐT", "Email", "Địa chỉ", "Số đơn"};
        tableModel = new DefaultTableModel(columns, 0);
        
        tableCustomers = new JTable(tableModel);
        tableCustomers.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(tableCustomers);
        add(scrollPane, BorderLayout.CENTER);
        
        // Panel nút
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton btnAdd = new JButton("Thêm KH");
        btnAdd.addActionListener(e -> showAddCustomerDialog());
        
        JButton btnEdit = new JButton("Sửa KH");
        btnEdit.addActionListener(e -> showEditCustomerDialog());
        
        JButton btnDelete = new JButton("Xóa KH");
        btnDelete.addActionListener(e -> deleteCustomer());
        
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnDelete);
        
        add(buttonPanel, BorderLayout.SOUTH);
        
        refreshTable();
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (KhachHang customer : danhSachKhachHang) {
            tableModel.addRow(new Object[]{
                customer.getMaKhachHang(),
                customer.getTenKhachHang(),
                customer.getSoDienThoai(),
                customer.getEmail(),
                customer.getDiaChi(),
                customer.getLichSuMuaHang().size()
            });
        }
    }

    private void showAddCustomerDialog() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Thêm Khách Hàng Mới");
        dialog.setSize(400, 300);
        dialog.setModal(true);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        panel.add(new JLabel("Mã KH:"));
        JTextField txtMaKH = new JTextField();
        panel.add(txtMaKH);
        
        panel.add(new JLabel("Tên KH:"));
        JTextField txtTenKH = new JTextField();
        panel.add(txtTenKH);
        
        panel.add(new JLabel("Số ĐT:"));
        JTextField txtSDT = new JTextField();
        panel.add(txtSDT);
        
        panel.add(new JLabel("Email:"));
        JTextField txtEmail = new JTextField();
        panel.add(txtEmail);
        
        panel.add(new JLabel("Địa chỉ:"));
        JTextField txtDiaChi = new JTextField();
        panel.add(txtDiaChi);
        
        JButton btnSave = new JButton("Lưu");
        btnSave.addActionListener(e -> {
            if (validateForm(txtMaKH, txtTenKH, txtSDT)) {
                KhachHang newCustomer = new KhachHang(
                    txtMaKH.getText().trim(),
                    txtTenKH.getText().trim(),
                    txtSDT.getText().trim(),
                    txtEmail.getText().trim(),
                    txtDiaChi.getText().trim()
                );
                danhSachKhachHang.add(newCustomer);
                truyCapDuLieu.luuDanhSachKhachHang(danhSachKhachHang);
                refreshTable();
                JOptionPane.showMessageDialog(dialog, "Thêm khách hàng thành công!");
                dialog.dispose();
            }
        });
        
        dialog.add(panel, BorderLayout.CENTER);
        dialog.add(btnSave, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private boolean validateForm(JTextField ma, JTextField ten, JTextField sdt) {
        if (ma.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mã khách hàng");
            return false;
        }
        if (ten.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên khách hàng");
            return false;
        }
        if (sdt.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số điện thoại");
            return false;
        }
        return true;
    }

    private void showEditCustomerDialog() {
        int selectedRow = tableCustomers.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn khách hàng để sửa");
            return;
        }
        JOptionPane.showMessageDialog(this, "Chức năng sửa khách hàng");
    }

    private void deleteCustomer() {
        int selectedRow = tableCustomers.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn khách hàng để xóa");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc chắn muốn xóa khách hàng này?", "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            String customerId = (String) tableModel.getValueAt(selectedRow, 0);
            danhSachKhachHang.removeIf(kh -> kh.getMaKhachHang().equals(customerId));
            truyCapDuLieu.luuDanhSachKhachHang(danhSachKhachHang);
            refreshTable();
        }
    }

    public void refreshData(List<KhachHang> danhSachKhachHang) {
        this.danhSachKhachHang = danhSachKhachHang;
        refreshTable();
    }
}