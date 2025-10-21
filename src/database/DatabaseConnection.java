package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Class quản lý kết nối đến MySQL Database
 * Hỗ trợ tự động tạo database và bảng nếu chưa tồn tại (Code First)
 */
public class DatabaseConnection {
    private static final String DB_NAME = "quanlysinhvien";
    private static final String URL = "jdbc:mysql://localhost:3306/" + DB_NAME;
    private static final String URL_WITHOUT_DB = "jdbc:mysql://localhost:3306/";
    private static final String USERNAME = "root";
    private static final String PASSWORD = ""; // Thay đổi password của bạn tại đây
    
    private static Connection connection = null;
    private static boolean isInitialized = false;
    
    /**
     * Khởi tạo database và bảng nếu chưa tồn tại
     */
    private static void initializeDatabase() {
        if (isInitialized) {
            return;
        }
        
        Connection tempConn = null;
        Statement stmt = null;
        
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Kết nối đến MySQL server (không chỉ định database)
            tempConn = DriverManager.getConnection(URL_WITHOUT_DB, USERNAME, PASSWORD);
            stmt = tempConn.createStatement();
            
            // Tạo database nếu chưa tồn tại
            String createDatabaseSQL = "CREATE DATABASE IF NOT EXISTS " + DB_NAME + 
                                      " CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci";
            stmt.executeUpdate(createDatabaseSQL);
            System.out.println("✓ Database '" + DB_NAME + "' đã sẵn sàng!");
            
            // Chuyển sang database vừa tạo
            stmt.executeUpdate("USE " + DB_NAME);
            
            // Tạo bảng SinhVien nếu chưa tồn tại
            String createTableSQL = "CREATE TABLE IF NOT EXISTS SinhVien (" +
                                   "MaSV VARCHAR(20) PRIMARY KEY, " +
                                   "HoTen VARCHAR(100) NOT NULL, " +
                                   "Lop VARCHAR(50) NOT NULL, " +
                                   "GPA FLOAT CHECK (GPA >= 0.0 AND GPA <= 4.0)" +
                                   ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci";
            stmt.executeUpdate(createTableSQL);
            System.out.println("✓ Bảng 'SinhVien' đã sẵn sàng!");
            
            // Kiểm tra và thêm dữ liệu mẫu nếu bảng rỗng
            var rs = stmt.executeQuery("SELECT COUNT(*) as count FROM SinhVien");
            if (rs.next() && rs.getInt("count") == 0) {
                String insertSampleData = 
                    "INSERT INTO SinhVien (MaSV, HoTen, Lop, GPA) VALUES " +
                    "('SV001', 'Nguyen Van A', 'D21CQCN01-B', 3.5), " +
                    "('SV002', 'Tran Thi B', 'D21CQCN02-B', 3.8), " +
                    "('SV003', 'Le Van C', 'D21CQCN01-B', 3.2)";
                stmt.executeUpdate(insertSampleData);
                System.out.println("✓ Đã thêm dữ liệu mẫu!");
            }
            rs.close();
            
            isInitialized = true;
            System.out.println("✓ Khởi tạo database hoàn tất!");
            
        } catch (ClassNotFoundException e) {
            System.err.println("✗ Không tìm thấy MySQL JDBC Driver!");
            System.err.println("  Hãy đảm bảo file mysql-connector-java.jar đã được thêm vào thư mục lib/");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("✗ Lỗi khi khởi tạo database!");
            System.err.println("  Kiểm tra:");
            System.err.println("  1. XAMPP MySQL đã được khởi động chưa?");
            System.err.println("  2. Username và password có đúng không?");
            System.err.println("  3. MySQL đang chạy ở port 3306?");
            e.printStackTrace();
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (tempConn != null) tempConn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    /**
     * Thiết lập kết nối đến database
     * Tự động tạo database và bảng nếu chưa tồn tại
     * @return Connection object
     */
    public static Connection getConnection() {
        try {
            // Khởi tạo database và bảng lần đầu tiên
            if (!isInitialized) {
                initializeDatabase();
            }
            
            if (connection == null || connection.isClosed()) {
                // Load MySQL JDBC Driver
                Class.forName("com.mysql.cj.jdbc.Driver");
                
                // Tạo kết nối đến database
                connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                System.out.println("✓ Kết nối database thành công!");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("✗ Không tìm thấy MySQL JDBC Driver!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("✗ Lỗi kết nối database!");
            e.printStackTrace();
        }
        return connection;
    }
    
    /**
     * Đóng kết nối database
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("✓ Đã đóng kết nối database!");
            }
        } catch (SQLException e) {
            System.err.println("✗ Lỗi khi đóng kết nối!");
            e.printStackTrace();
        }
    }
    
    /**
     * Reset trạng thái khởi tạo (dùng cho testing)
     */
    public static void resetInitialization() {
        isInitialized = false;
    }
}
