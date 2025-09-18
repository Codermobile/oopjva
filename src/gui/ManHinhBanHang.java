package gui;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import models.SanPham;
import models.KhachHang;
import dao.TruyCapDuLieu;

public class ManHinhBanHang extends JPanel {
    private List<SanPham> danhSachSanPham;
    private List<KhachHang> danhSachKhachHang;
    private TruyCapDuLieu truyCapDuLieu;
    
    private DefaultTableModel cartModel;
    private DefaultTableModel productsModel;
    private JTable tableCart;
    private JTable tableProducts;
    private JLabel lblTotal;
    private List<SanPham> cart;

    public ManHinhBanHang(List<SanPham> danhSachSanPham, List<KhachHang> danhSachKhachHang, TruyCapDuLieu truyCapDuLieu) {
        this.danhSachSanPham = danhSachSanPham;
        this.danhSachKhachHang = danhSachKhachHang;
        this.truyCapDuLieu = truyCapDuLieu;
        this.cart = new ArrayList<>();
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        initUI();
    }

    private void initUI() {
        // Panel tiêu đề
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        
        JLabel titleLabel = new JLabel("BÁN HÀNG", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        
        add(headerPanel, BorderLayout.NORTH);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setResizeWeight(0.6);
        splitPane.setDividerLocation(600);
        
        // Panel trái - Danh sách sản phẩm
        JPanel productsPanel = new JPanel(new BorderLayout(10, 10));
        productsPanel.setBorder(BorderFactory.createTitledBorder("Danh sách sản phẩm"));
        
        // Bảng sản phẩm
        String[] productsColumns = {"Mã SP", "Tên SP", "Thương hiệu", "Giá", "Số lượng tồn", "Danh mục"};
        productsModel = new DefaultTableModel(productsColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tableProducts = new JTable(productsModel);
        tableProducts.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tableProducts.setRowHeight(25);
        
        JScrollPane scrollProducts = new JScrollPane(tableProducts);
        productsPanel.add(scrollProducts, BorderLayout.CENTER);
        
        // Panel tìm kiếm
        JPanel searchPanel = new JPanel(new BorderLayout(5, 5));
        searchPanel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        
        JTextField txtSearch = new JTextField();
        txtSearch.setToolTipText("Nhập tên hoặc mã sản phẩm để tìm kiếm...");
        
        JButton btnSearch = new JButton("Tìm kiếm");
        btnSearch.addActionListener(e -> searchProducts(txtSearch.getText()));
        
        JButton btnClearSearch = new JButton("Xóa");
        btnClearSearch.addActionListener(e -> {
            txtSearch.setText("");
            loadProducts();
        });
        
        JPanel searchButtonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchButtonPanel.add(btnSearch);
        searchButtonPanel.add(btnClearSearch);
        
        searchPanel.add(new JLabel("Tìm kiếm: "), BorderLayout.WEST);
        searchPanel.add(txtSearch, BorderLayout.CENTER);
        searchPanel.add(searchButtonPanel, BorderLayout.EAST);
        
        // Panel nút thêm vào giỏ
        JPanel addToCartPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnAddToCart = new JButton("Thêm vào giỏ");
        btnAddToCart.addActionListener(e -> addToCart());
        addToCartPanel.add(btnAddToCart);
        
        JPanel productsBottomPanel = new JPanel(new BorderLayout());
        productsBottomPanel.add(searchPanel, BorderLayout.NORTH);
        productsBottomPanel.add(addToCartPanel, BorderLayout.SOUTH);
        
        productsPanel.add(productsBottomPanel, BorderLayout.SOUTH);
        
        // Panel phải - Giỏ hàng
        JPanel cartPanel = new JPanel(new BorderLayout(10, 10));
        cartPanel.setBorder(BorderFactory.createTitledBorder("Giỏ hàng"));
        
        // Bảng giỏ hàng
        String[] cartColumns = {"Mã SP", "Tên SP", "Đơn giá", "Số lượng", "Thành tiền"};
        cartModel = new DefaultTableModel(cartColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tableCart = new JTable(cartModel);
        tableCart.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tableCart.setRowHeight(25);
        
        JScrollPane scrollCart = new JScrollPane(tableCart);
        cartPanel.add(scrollCart, BorderLayout.CENTER);
        
        // Panel tổng tiền và nút thanh toán
        JPanel totalPanel = new JPanel(new BorderLayout(10, 10));
        totalPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        
        JPanel totalInfoPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        totalInfoPanel.add(new JLabel("Tổng tiền: "));
        lblTotal = new JLabel("0₫");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
        lblTotal.setForeground(Color.RED);
        totalInfoPanel.add(lblTotal);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        JButton btnClearCart = new JButton("Xóa giỏ");
        btnClearCart.addActionListener(e -> clearCart());
        
        JButton btnCheckout = new JButton("Thanh toán");
        btnCheckout.setBackground(new Color(0, 153, 0));
        btnCheckout.setForeground(Color.WHITE);
        btnCheckout.addActionListener(e -> checkout());
        
        buttonPanel.add(btnClearCart);
        buttonPanel.add(btnCheckout);
        
        totalPanel.add(totalInfoPanel, BorderLayout.NORTH);
        totalPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        cartPanel.add(totalPanel, BorderLayout.SOUTH);
        
        splitPane.setLeftComponent(productsPanel);
        splitPane.setRightComponent(cartPanel);
        
        add(splitPane, BorderLayout.CENTER);
        
        // Tải dữ liệu sản phẩm
        loadProducts();
    }

    private void loadProducts() {
        productsModel.setRowCount(0);
        for (SanPham product : danhSachSanPham) {
            // Chỉ hiển thị sản phẩm còn hàng
            if (product.getSoLuong() > 0) {
                productsModel.addRow(new Object[]{
                    product.getMaSanPham(),
                    product.getTenSanPham(),
                    product.getThuongHieu(),
                    String.format("%,.0f", product.getGia()) + "₫",
                    product.getSoLuong(),
                    product.getDanhMuc()
                });
            }
        }
    }

    private void searchProducts(String keyword) {
        productsModel.setRowCount(0);
        for (SanPham product : danhSachSanPham) {
            if (product.getSoLuong() > 0 && 
                (product.getMaSanPham().toLowerCase().contains(keyword.toLowerCase()) ||
                 product.getTenSanPham().toLowerCase().contains(keyword.toLowerCase()) ||
                 product.getThuongHieu().toLowerCase().contains(keyword.toLowerCase()))) {
                
                productsModel.addRow(new Object[]{
                    product.getMaSanPham(),
                    product.getTenSanPham(),
                    product.getThuongHieu(),
                    String.format("%,.0f", product.getGia()) + "₫",
                    product.getSoLuong(),
                    product.getDanhMuc()
                });
            }
        }
    }

    private void addToCart() {
        int selectedRow = tableProducts.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm để thêm vào giỏ", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String productId = (String) productsModel.getValueAt(selectedRow, 0);
        SanPham product = danhSachSanPham.stream()
                .filter(sp -> sp.getMaSanPham().equals(productId))
                .findFirst()
                .orElse(null);
        
        if (product != null) {
            // Kiểm tra số lượng tồn kho
            if (product.getSoLuong() <= 0) {
                JOptionPane.showMessageDialog(this, "Sản phẩm đã hết hàng!", "Thông báo", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Kiểm tra nếu sản phẩm đã có trong giỏ
            for (int i = 0; i < cart.size(); i++) {
                SanPham cartItem = cart.get(i);
                if (cartItem.getMaSanPham().equals(productId)) {
                    // Tăng số lượng nếu đã có trong giỏ
                    if (cartItem.getSoLuong() >= product.getSoLuong()) {
                        JOptionPane.showMessageDialog(this, 
                            "Số lượng trong giỏ đã đạt tối đa tồn kho!\nTồn kho: " + product.getSoLuong(), 
                            "Thông báo", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    
                    cart.set(i, product); // Cập nhật lại sản phẩm (số lượng sẽ được xử lý ở bước thanh toán)
                    updateCartTable();
                    JOptionPane.showMessageDialog(this, "Đã cập nhật số lượng sản phẩm trong giỏ!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
            }
            
            // Thêm mới vào giỏ hàng
            cart.add(product);
            cartModel.addRow(new Object[]{
                product.getMaSanPham(),
                product.getTenSanPham(),
                String.format("%,.0f", product.getGia()) + "₫",
                1,
                String.format("%,.0f", product.getGia()) + "₫"
            });
            
            updateTotal();
            JOptionPane.showMessageDialog(this, "Đã thêm sản phẩm vào giỏ hàng!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void updateCartTable() {
        cartModel.setRowCount(0);
        for (SanPham product : cart) {
            cartModel.addRow(new Object[]{
                product.getMaSanPham(),
                product.getTenSanPham(),
                String.format("%,.0f", product.getGia()) + "₫",
                1, // Mặc định mỗi lần thêm là 1 sản phẩm
                String.format("%,.0f", product.getGia()) + "₫"
            });
        }
        updateTotal();
    }

    private void updateTotal() {
        double total = cart.stream()
                .mapToDouble(SanPham::getGia)
                .sum();
        lblTotal.setText(String.format("%,.0f", total) + "₫");
    }

    private void clearCart() {
        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Giỏ hàng đang trống!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc chắn muốn xóa toàn bộ giỏ hàng?", 
            "Xác nhận xóa giỏ hàng", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            cart.clear();
            cartModel.setRowCount(0);
            lblTotal.setText("0₫");
            JOptionPane.showMessageDialog(this, "Đã xóa toàn bộ giỏ hàng!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void checkout() {
        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Giỏ hàng trống. Vui lòng thêm sản phẩm vào giỏ!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        double total = cart.stream()
                .mapToDouble(SanPham::getGia)
                .sum();
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Xác nhận thanh toán?\nTổng tiền: " + String.format("%,.0f", total) + "₫", 
            "Xác nhận thanh toán", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            // Cập nhật số lượng tồn kho
            for (SanPham cartProduct : cart) {
                SanPham originalProduct = danhSachSanPham.stream()
                        .filter(sp -> sp.getMaSanPham().equals(cartProduct.getMaSanPham()))
                        .findFirst()
                        .orElse(null);
                
                if (originalProduct != null) {
                    originalProduct.setSoLuong(originalProduct.getSoLuong() - 1);
                }
            }
            
            // Lưu dữ liệu
            truyCapDuLieu.luuDanhSachSanPham(danhSachSanPham);
            
            // Xóa giỏ hàng
            cart.clear();
            cartModel.setRowCount(0);
            lblTotal.setText("0₫");
            
            // Reload danh sách sản phẩm
            loadProducts();
            
            JOptionPane.showMessageDialog(this, 
                "Thanh toán thành công!\nTổng tiền: " + String.format("%,.0f", total) + "₫", 
                "Thành công", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void refreshData(List<SanPham> danhSachSanPham, List<KhachHang> danhSachKhachHang) {
        this.danhSachSanPham = danhSachSanPham;
        this.danhSachKhachHang = danhSachKhachHang;
        cart.clear();
        cartModel.setRowCount(0);
        lblTotal.setText("0₫");
        loadProducts();
    }
}