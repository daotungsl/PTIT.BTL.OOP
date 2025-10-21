package dao;

import database.DatabaseConnection;
import model.SinhVien;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object - Thực hiện các thao tác CRUD với database
 * Cải tiến với đóng connection và PreparedStatement linh hoạt
 */
public class SinhVienDAO {
    
    /**
     * Lấy danh sách tất cả sinh viên
     * @return List<SinhVien>
     */
    public List<SinhVien> getAllSinhVien() {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM SinhVien";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                SinhVien sv = new SinhVien();
                sv.setMaSV(rs.getString("MaSV"));
                sv.setHoTen(rs.getString("HoTen"));
                sv.setLop(rs.getString("Lop"));
                sv.setGpa(rs.getFloat("GPA"));
                list.add(sv);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách sinh viên!");
            e.printStackTrace();
        } finally {
            // Đóng resources theo đúng thứ tự
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) DatabaseConnection.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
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
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, sv.getMaSV());
            pstmt.setString(2, sv.getHoTen());
            pstmt.setString(3, sv.getLop());
            pstmt.setFloat(4, sv.getGpa());
            
            int result = pstmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm sinh viên!");
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) DatabaseConnection.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    /**
     * Cập nhật thông tin sinh viên
     * @param sv SinhVien object
     * @return true nếu thành công, false nếu thất bại
     */
    public boolean updateSinhVien(SinhVien sv) {
        String sql = "UPDATE SinhVien SET HoTen = ?, Lop = ?, GPA = ? WHERE MaSV = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, sv.getHoTen());
            pstmt.setString(2, sv.getLop());
            pstmt.setFloat(3, sv.getGpa());
            pstmt.setString(4, sv.getMaSV());
            
            int result = pstmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật sinh viên!");
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) DatabaseConnection.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    /**
     * Xóa sinh viên theo mã
     * @param maSV Mã sinh viên
     * @return true nếu thành công, false nếu thất bại
     */
    public boolean deleteSinhVien(String maSV) {
        String sql = "DELETE FROM SinhVien WHERE MaSV = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, maSV);
            
            int result = pstmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa sinh viên!");
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) DatabaseConnection.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    /**
     * Kiểm tra mã sinh viên đã tồn tại chưa
     * @param maSV Mã sinh viên
     * @return true nếu đã tồn tại, false nếu chưa tồn tại
     */
    public boolean isMaSVExist(String maSV) {
        String sql = "SELECT MaSV FROM SinhVien WHERE MaSV = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, maSV);
            
            rs = pstmt.executeQuery();
            boolean exists = rs.next();
            
            return exists;
        } catch (SQLException e) {
            System.err.println("Lỗi khi kiểm tra mã sinh viên!");
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) DatabaseConnection.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    /**
     * Tìm kiếm sinh viên theo điều kiện động
     * Lấy cảm hứng từ Code2.java - PreparedStatement với điều kiện linh hoạt
     * @param hoTen Họ tên (có thể để null hoặc rỗng để bỏ qua)
     * @param lop Lớp (có thể để null hoặc rỗng để bỏ qua)
     * @param minGPA GPA tối thiểu (có thể để null để bỏ qua)
     * @return List<SinhVien> danh sách sinh viên tìm được
     */
    public List<SinhVien> searchSinhVien(String hoTen, String lop, Float minGPA) {
        List<SinhVien> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM SinhVien WHERE 1=1");
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        // Xây dựng câu query động dựa trên điều kiện
        if (hoTen != null && !hoTen.trim().isEmpty()) {
            sql.append(" AND HoTen LIKE ?");
        }
        if (lop != null && !lop.trim().isEmpty()) {
            sql.append(" AND Lop = ?");
        }
        if (minGPA != null) {
            sql.append(" AND GPA >= ?");
        }
        
        try {
            conn = DatabaseConnection.getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            
            // Set parameters động
            int paramIndex = 1;
            if (hoTen != null && !hoTen.trim().isEmpty()) {
                pstmt.setString(paramIndex++, "%" + hoTen + "%");
            }
            if (lop != null && !lop.trim().isEmpty()) {
                pstmt.setString(paramIndex++, lop);
            }
            if (minGPA != null) {
                pstmt.setFloat(paramIndex++, minGPA);
            }
            
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                SinhVien sv = new SinhVien();
                sv.setMaSV(rs.getString("MaSV"));
                sv.setHoTen(rs.getString("HoTen"));
                sv.setLop(rs.getString("Lop"));
                sv.setGpa(rs.getFloat("GPA"));
                list.add(sv);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm kiếm sinh viên!");
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) DatabaseConnection.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return list;
    }
}
