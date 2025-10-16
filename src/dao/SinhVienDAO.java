package dao;

import database.DatabaseConnection;
import model.SinhVien;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object - Thực hiện các thao tác CRUD với database
 */
public class SinhVienDAO {
    
    /**
     * Lấy danh sách tất cả sinh viên
     * @return List<SinhVien>
     */
    public List<SinhVien> getAllSinhVien() {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM SinhVien";
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                SinhVien sv = new SinhVien();
                sv.setMaSV(rs.getString("MaSV"));
                sv.setHoTen(rs.getString("HoTen"));
                sv.setLop(rs.getString("Lop"));
                sv.setGpa(rs.getFloat("GPA"));
                list.add(sv);
            }
            
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách sinh viên!");
            e.printStackTrace();
        }
        
        return list;
    }
    
    /**
     * Thêm sinh viên mới
     * @param sv SinhVien object
     * @return true nếu thành công, false nếu thất bại
     */
    public boolean addSinhVien(SinhVien sv) {
        String sql = "INSERT INTO SinhVien (MaSV, HoTen, Lop, GPA) VALUES (?, ?, ?, ?)";
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, sv.getMaSV());
            pstmt.setString(2, sv.getHoTen());
            pstmt.setString(3, sv.getLop());
            pstmt.setFloat(4, sv.getGpa());
            
            int result = pstmt.executeUpdate();
            pstmt.close();
            
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm sinh viên!");
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Cập nhật thông tin sinh viên
     * @param sv SinhVien object
     * @return true nếu thành công, false nếu thất bại
     */
    public boolean updateSinhVien(SinhVien sv) {
        String sql = "UPDATE SinhVien SET HoTen = ?, Lop = ?, GPA = ? WHERE MaSV = ?";
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, sv.getHoTen());
            pstmt.setString(2, sv.getLop());
            pstmt.setFloat(3, sv.getGpa());
            pstmt.setString(4, sv.getMaSV());
            
            int result = pstmt.executeUpdate();
            pstmt.close();
            
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật sinh viên!");
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Xóa sinh viên theo mã
     * @param maSV Mã sinh viên
     * @return true nếu thành công, false nếu thất bại
     */
    public boolean deleteSinhVien(String maSV) {
        String sql = "DELETE FROM SinhVien WHERE MaSV = ?";
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, maSV);
            
            int result = pstmt.executeUpdate();
            pstmt.close();
            
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa sinh viên!");
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Kiểm tra mã sinh viên đã tồn tại chưa
     * @param maSV Mã sinh viên
     * @return true nếu đã tồn tại, false nếu chưa tồn tại
     */
    public boolean isMaSVExist(String maSV) {
        String sql = "SELECT MaSV FROM SinhVien WHERE MaSV = ?";
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, maSV);
            
            ResultSet rs = pstmt.executeQuery();
            boolean exists = rs.next();
            
            rs.close();
            pstmt.close();
            
            return exists;
        } catch (SQLException e) {
            System.err.println("Lỗi khi kiểm tra mã sinh viên!");
            e.printStackTrace();
            return false;
        }
    }
}
