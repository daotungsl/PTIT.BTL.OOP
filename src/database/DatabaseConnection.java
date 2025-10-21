package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Class quản lý kết nối đến MySQL Database
 * Áp dụng pattern từ code mẫu với cải tiến
 */
public class DatabaseConnection {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/quanlysinhvien";
    private static final String USERNAME = "root";
    private static final String PASSWORD = ""; // Thay đổi password của bạn tại đây
    
    /**
     * Thiết lập kết nối đến database
     * Mỗi lần gọi sẽ tạo connection mới để tránh lỗi connection timeout
     * @return Connection object
     */
    public static Connection getConnection() {
        Connection connection = null;
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Tạo kết nối
            connection = DriverManager.getConnection(DB_URL, USERNAME, PASSWORD);
            System.out.println("connect successfully!");
            
        } catch (ClassNotFoundException e) {
            System.out.println("Không tìm thấy MySQL JDBC Driver!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("connect failure!");
            e.printStackTrace();
        }
        return connection;
    }
    
    /**
     * Đóng kết nối database
     * @param connection Connection cần đóng
     */
    public static void closeConnection(Connection connection) {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Đã đóng kết nối database!");
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi đóng kết nối!");
            e.printStackTrace();
        }
    }
}
