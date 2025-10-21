package test;

import database.DatabaseConnection;
import dao.SinhVienDAO;
import model.SinhVien;
import java.sql.Connection;
import java.util.List;

/**
 * Class test kết nối database và chức năng Code First
 * Chạy class này để kiểm tra:
 * - Kết nối MySQL
 * - Tự động tạo database
 * - Tự động tạo bảng
 * - Tự động thêm dữ liệu mẫu
 */
public class TestDatabaseConnection {
    
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("   TEST KẾT NỐI DATABASE - CODE FIRST APPROACH   ");
        System.out.println("=================================================\n");
        
        // Test 1: Kết nối database
        System.out.println("📌 Test 1: Kiểm tra kết nối database...");
        Connection conn = DatabaseConnection.getConnection();
        
        if (conn != null) {
            System.out.println("✅ Kết nối thành công!");
            System.out.println("   - Database 'quanlysinhvien' đã được tạo (nếu chưa có)");
            System.out.println("   - Bảng 'SinhVien' đã được tạo (nếu chưa có)");
            System.out.println("   - Dữ liệu mẫu đã được thêm (nếu bảng rỗng)\n");
        } else {
            System.out.println("❌ Kết nối thất bại!");
            System.out.println("   Kiểm tra:");
            System.out.println("   1. XAMPP MySQL đã được khởi động chưa?");
            System.out.println("   2. Username và password có đúng không?");
            return;
        }
        
        // Test 2: Đọc dữ liệu từ database
        System.out.println("📌 Test 2: Đọc dữ liệu từ database...");
        SinhVienDAO dao = new SinhVienDAO();
        List<SinhVien> danhSach = dao.getAllSinhVien();
        
        if (danhSach != null && !danhSach.isEmpty()) {
            System.out.println("✅ Đọc dữ liệu thành công!");
            System.out.println("   Số lượng sinh viên: " + danhSach.size());
            System.out.println("\n📋 Danh sách sinh viên:\n");
            
            System.out.println("┌─────────┬──────────────────────┬────────────────┬──────┐");
            System.out.println("│  Mã SV  │       Họ Tên         │      Lớp       │ GPA  │");
            System.out.println("├─────────┼──────────────────────┼────────────────┼──────┤");
            
            for (SinhVien sv : danhSach) {
                System.out.printf("│ %-7s │ %-20s │ %-14s │ %.2f │%n",
                    sv.getMaSV(),
                    sv.getHoTen(),
                    sv.getLop(),
                    sv.getGpa()
                );
            }
            
            System.out.println("└─────────┴──────────────────────┴────────────────┴──────┘\n");
        } else {
            System.out.println("⚠️  Database rỗng hoặc có lỗi khi đọc dữ liệu\n");
        }
        
        // Test 3: Test các chức năng CRUD cơ bản
        System.out.println("📌 Test 3: Test chức năng thêm sinh viên...");
        SinhVien svTest = new SinhVien("TEST001", "Nguyen Van Test", "D21CQCN03-B", 3.0f);
        
        // Kiểm tra xem sinh viên test đã tồn tại chưa
        if (!dao.isMaSVExist("TEST001")) {
            boolean added = dao.addSinhVien(svTest);
            if (added) {
                System.out.println("✅ Thêm sinh viên test thành công!");
                System.out.println("   Mã SV: TEST001");
                
                // Xóa sinh viên test sau khi thêm
                boolean deleted = dao.deleteSinhVien("TEST001");
                if (deleted) {
                    System.out.println("✅ Đã xóa sinh viên test (cleanup)");
                }
            } else {
                System.out.println("❌ Thêm sinh viên test thất bại!");
            }
        } else {
            System.out.println("⚠️  Sinh viên TEST001 đã tồn tại, bỏ qua test thêm");
        }
        
        // Kết thúc
        System.out.println("\n=================================================");
        System.out.println("            ✅ HOÀN TẤT TẤT CẢ TEST             ");
        System.out.println("=================================================");
        System.out.println("\n💡 Tips:");
        System.out.println("   - Bạn có thể xem database qua phpMyAdmin:");
        System.out.println("     http://localhost/phpmyadmin");
        System.out.println("   - Database: quanlysinhvien");
        System.out.println("   - Bảng: SinhVien");
        System.out.println("\n🚀 Giờ bạn có thể chạy ứng dụng chính!");
        System.out.println("   File: src/view/SinhVienForm.java");
        
        // Đóng kết nối
        DatabaseConnection.closeConnection();
    }
}
