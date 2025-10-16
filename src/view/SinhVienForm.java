package view;

import dao.SinhVienDAO;
import model.SinhVien;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * Form GUI quản lý sinh viên
 */
public class SinhVienForm extends JFrame {
    // Components
    private JTextField txtMaSV, txtHoTen, txtLop, txtGPA;
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton btnHienThi, btnThem, btnCapNhat, btnXoa, btnReset;
    
    // DAO
    private SinhVienDAO sinhVienDAO;
    
    public SinhVienForm() {
        sinhVienDAO = new SinhVienDAO();
        initComponents();
        setTitle("QUẢN LÝ SINH VIÊN");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Form panel (phía trên)
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Thông tin sinh viên"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Mã SV
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Mã SV:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        txtMaSV = new JTextField(20);
        formPanel.add(txtMaSV, gbc);
        
        // Họ tên
        gbc.gridx = 2; gbc.gridy = 0;
        formPanel.add(new JLabel("Họ tên:"), gbc);
        gbc.gridx = 3; gbc.gridy = 0;
        txtHoTen = new JTextField(20);
        formPanel.add(txtHoTen, gbc);
        
        // Lớp
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Lớp:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        txtLop = new JTextField(20);
        formPanel.add(txtLop, gbc);
        
        // GPA
        gbc.gridx = 2; gbc.gridy = 1;
        formPanel.add(new JLabel("GPA:"), gbc);
        gbc.gridx = 3; gbc.gridy = 1;
        txtGPA = new JTextField(20);
        formPanel.add(txtGPA, gbc);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBorder(BorderFactory.createTitledBorder("Chức năng"));
        
        btnHienThi = new JButton("Hiển thị");
        btnThem = new JButton("Thêm");
        btnCapNhat = new JButton("Cập nhật");
        btnXoa = new JButton("Xóa");
        btnReset = new JButton("Reset");
        
        // Thêm icon và màu sắc cho buttons
        btnHienThi.setBackground(new Color(100, 149, 237));
        btnThem.setBackground(new Color(60, 179, 113));
        btnCapNhat.setBackground(new Color(255, 165, 0));
        btnXoa.setBackground(new Color(220, 20, 60));
        btnReset.setBackground(new Color(128, 128, 128));
        
        // Đặt màu chữ trắng cho buttons
        btnHienThi.setForeground(Color.WHITE);
        btnThem.setForeground(Color.WHITE);
        btnCapNhat.setForeground(Color.WHITE);
        btnXoa.setForeground(Color.WHITE);
        btnReset.setForeground(Color.WHITE);
        
        buttonPanel.add(btnHienThi);
        buttonPanel.add(btnThem);
        buttonPanel.add(btnCapNhat);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnReset);
        
        // Table panel (phía dưới)
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Danh sách sinh viên"));
        
        String[] columns = {"Mã SV", "Họ tên", "Lớp", "GPA"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Không cho phép edit trực tiếp trên table
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(table);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        // Thêm các panel vào main panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(tablePanel, BorderLayout.CENTER);
        
        add(mainPanel);
        
        // Add event listeners
        addEventListeners();
    }
    
    private void addEventListeners() {
        // Nút Hiển thị
        btnHienThi.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadTableData();
            }
        });
        
        // Nút Thêm
        btnThem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                themSinhVien();
            }
        });
        
        // Nút Cập nhật
        btnCapNhat.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                capNhatSinhVien();
            }
        });
        
        // Nút Xóa
        btnXoa.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                xoaSinhVien();
            }
        });
        
        // Nút Reset
        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetForm();
            }
        });
        
        // Sự kiện click vào hàng trong bảng
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow >= 0) {
                    txtMaSV.setText(tableModel.getValueAt(selectedRow, 0).toString());
                    txtHoTen.setText(tableModel.getValueAt(selectedRow, 1).toString());
                    txtLop.setText(tableModel.getValueAt(selectedRow, 2).toString());
                    txtGPA.setText(tableModel.getValueAt(selectedRow, 3).toString());
                }
            }
        });
    }
    
    /**
     * Hiển thị dữ liệu lên bảng
     */
    private void loadTableData() {
        tableModel.setRowCount(0); // Xóa dữ liệu cũ
        List<SinhVien> list = sinhVienDAO.getAllSinhVien();
        
        for (SinhVien sv : list) {
            Object[] row = {
                sv.getMaSV(),
                sv.getHoTen(),
                sv.getLop(),
                sv.getGpa()
            };
            tableModel.addRow(row);
        }
        
        JOptionPane.showMessageDialog(this, 
            "Đã tải " + list.size() + " sinh viên!", 
            "Thông báo", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Thêm sinh viên mới
     */
    private void themSinhVien() {
        // Kiểm tra dữ liệu đầu vào
        if (txtMaSV.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Mã sinh viên không được để trống!", 
                "Lỗi", 
                JOptionPane.ERROR_MESSAGE);
            txtMaSV.requestFocus();
            return;
        }
        
        if (txtHoTen.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Họ tên không được để trống!", 
                "Lỗi", 
                JOptionPane.ERROR_MESSAGE);
            txtHoTen.requestFocus();
            return;
        }
        
        if (txtLop.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Lớp không được để trống!", 
                "Lỗi", 
                JOptionPane.ERROR_MESSAGE);
            txtLop.requestFocus();
            return;
        }
        
        // Kiểm tra GPA
        float gpa;
        try {
            gpa = Float.parseFloat(txtGPA.getText().trim());
            if (gpa < 0.0 || gpa > 4.0) {
                JOptionPane.showMessageDialog(this, 
                    "GPA phải nằm trong khoảng 0.0 - 4.0!", 
                    "Lỗi", 
                    JOptionPane.ERROR_MESSAGE);
                txtGPA.requestFocus();
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                "GPA phải là số thực!", 
                "Lỗi", 
                JOptionPane.ERROR_MESSAGE);
            txtGPA.requestFocus();
            return;
        }
        
        // Kiểm tra mã trùng
        if (sinhVienDAO.isMaSVExist(txtMaSV.getText().trim())) {
            JOptionPane.showMessageDialog(this, 
                "Mã sinh viên đã tồn tại!", 
                "Lỗi", 
                JOptionPane.ERROR_MESSAGE);
            txtMaSV.requestFocus();
            return;
        }
        
        // Tạo đối tượng sinh viên
        SinhVien sv = new SinhVien(
            txtMaSV.getText().trim(),
            txtHoTen.getText().trim(),
            txtLop.getText().trim(),
            gpa
        );
        
        // Thêm vào database
        if (sinhVienDAO.addSinhVien(sv)) {
            JOptionPane.showMessageDialog(this, 
                "Thêm sinh viên thành công!", 
                "Thông báo", 
                JOptionPane.INFORMATION_MESSAGE);
            loadTableData();
            resetForm();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Thêm sinh viên thất bại!", 
                "Lỗi", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Cập nhật thông tin sinh viên
     */
    private void capNhatSinhVien() {
        // Kiểm tra đã chọn sinh viên chưa
        if (txtMaSV.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Vui lòng chọn sinh viên cần cập nhật!", 
                "Lỗi", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Kiểm tra mã sinh viên có tồn tại không
        if (!sinhVienDAO.isMaSVExist(txtMaSV.getText().trim())) {
            JOptionPane.showMessageDialog(this, 
                "Mã sinh viên không tồn tại!", 
                "Lỗi", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Kiểm tra dữ liệu
        if (txtHoTen.getText().trim().isEmpty() || txtLop.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Vui lòng nhập đầy đủ thông tin!", 
                "Lỗi", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Kiểm tra GPA
        float gpa;
        try {
            gpa = Float.parseFloat(txtGPA.getText().trim());
            if (gpa < 0.0 || gpa > 4.0) {
                JOptionPane.showMessageDialog(this, 
                    "GPA phải nằm trong khoảng 0.0 - 4.0!", 
                    "Lỗi", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                "GPA phải là số thực!", 
                "Lỗi", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Xác nhận cập nhật
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc muốn cập nhật sinh viên " + txtMaSV.getText() + "?", 
            "Xác nhận", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            SinhVien sv = new SinhVien(
                txtMaSV.getText().trim(),
                txtHoTen.getText().trim(),
                txtLop.getText().trim(),
                gpa
            );
            
            if (sinhVienDAO.updateSinhVien(sv)) {
                JOptionPane.showMessageDialog(this, 
                    "Cập nhật sinh viên thành công!", 
                    "Thông báo", 
                    JOptionPane.INFORMATION_MESSAGE);
                loadTableData();
                resetForm();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Cập nhật sinh viên thất bại!", 
                    "Lỗi", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Xóa sinh viên
     */
    private void xoaSinhVien() {
        // Kiểm tra đã chọn sinh viên chưa
        if (txtMaSV.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Vui lòng chọn sinh viên cần xóa!", 
                "Lỗi", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Xác nhận xóa
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc muốn xóa sinh viên " + txtMaSV.getText() + "?", 
            "Xác nhận", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (sinhVienDAO.deleteSinhVien(txtMaSV.getText().trim())) {
                JOptionPane.showMessageDialog(this, 
                    "Xóa sinh viên thành công!", 
                    "Thông báo", 
                    JOptionPane.INFORMATION_MESSAGE);
                loadTableData();
                resetForm();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Xóa sinh viên thất bại!", 
                    "Lỗi", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Reset form
     */
    private void resetForm() {
        txtMaSV.setText("");
        txtHoTen.setText("");
        txtLop.setText("");
        txtGPA.setText("");
        txtMaSV.requestFocus();
        table.clearSelection();
    }
    
    public static void main(String[] args) {
        // Set Look and Feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Chạy ứng dụng
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new SinhVienForm().setVisible(true);
            }
        });
    }
}
