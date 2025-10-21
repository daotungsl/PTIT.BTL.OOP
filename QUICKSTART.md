# QUICK START - Khởi động nhanh trong 5 phút

## 🚀 Bước 1: Cài đặt XAMPP
1. Download XAMPP: https://www.apachefriends.org/
2. Cài đặt và mở **XAMPP Control Panel**
3. Click **Start** bên cạnh **MySQL**
4. Thấy chữ màu xanh → Thành công! ✅

## 📂 Bước 2: Mở project trong NetBeans
1. Mở **NetBeans IDE**
2. **File → Open Project**
3. Chọn thư mục dự án này
4. Click **Open Project**

## 📚 Bước 3: Thêm MySQL Connector
1. Download MySQL Connector/J: https://dev.mysql.com/downloads/connector/j/
2. Copy file `.jar` vào thư mục `lib/` của project
3. Chuột phải project → **Properties** → **Libraries** → **Add JAR/Folder**
4. Chọn file jar vừa copy

## ⚙️ Bước 4: Kiểm tra cấu hình (Tùy chọn)
1. Mở `src/database/DatabaseConnection.java`
2. Xác nhận:
   ```java
   private static final String USERNAME = "root";
   private static final String PASSWORD = "";  // Mặc định để trống
   ```
3. **Chỉ sửa** nếu bạn đã đặt password cho MySQL

## ▶️ Bước 5: Chạy ứng dụng
1. Nhấn **F6** hoặc click nút ▶️ **Run Project**
2. Xem console, bạn sẽ thấy:
   ```
   ✓ Database 'quanlysinhvien' đã sẵn sàng!
   ✓ Bảng 'SinhVien' đã sẵn sàng!
   ✓ Đã thêm dữ liệu mẫu!
   ✓ Khởi tạo database hoàn tất!
   ```
3. **Hoàn thành!** 🎉 Database và bảng đã được tự động tạo!

## 🎨 Chỉnh sửa giao diện (Bonus)
1. Mở `src/view/SinhVienForm.java`
2. Click tab **Design** ở cuối cửa sổ
3. Kéo thả components từ Palette
4. Chỉnh sửa properties trong cửa sổ Properties

---

## ❓ Gặp vấn đề?

- **MySQL không khởi động được**: Xem [XAMPP_SETUP.md](XAMPP_SETUP.md#1-mysql-không-khởi-động-được)
- **Lỗi JDBC Driver**: Xem [XAMPP_SETUP.md](XAMPP_SETUP.md#2-không-tìm-thấy-mysql-jdbc-driver)
- **Lỗi kết nối**: Xem [XAMPP_SETUP.md](XAMPP_SETUP.md#3-lỗi-kết-nối-database)

---

📖 **Tài liệu chi tiết:**
- [XAMPP_SETUP.md](XAMPP_SETUP.md) - Hướng dẫn XAMPP và Code First approach
- [NETBEANS_GUIDE.md](NETBEANS_GUIDE.md) - Hướng dẫn NetBeans GUI Designer
- [README.md](README.md) - Tổng quan dự án
