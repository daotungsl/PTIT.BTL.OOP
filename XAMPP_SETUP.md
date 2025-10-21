# Hướng Dẫn Cài Đặt và Sử Dụng XAMPP với Dự Án

## 📋 Mục Lục
1. [Giới thiệu](#giới-thiệu)
2. [Cài đặt XAMPP](#cài-đặt-xampp)
3. [Khởi động MySQL](#khởi-động-mysql)
4. [Cấu hình Database (Tự động - Code First)](#cấu-hình-database-tự-động)
5. [Cấu hình Database (Thủ công - qua phpMyAdmin)](#cấu-hình-database-thủ-công)
6. [Xử lý Lỗi Thường Gặp](#xử-lý-lỗi-thường-gặp)

---

## 🎯 Giới thiệu

Dự án này sử dụng **MySQL** làm cơ sở dữ liệu. XAMPP là một công cụ miễn phí giúp bạn dễ dàng cài đặt và quản lý MySQL trên máy tính.

**Ưu điểm của Code First approach:**
- ✅ Không cần tạo database thủ công
- ✅ Tự động khởi tạo bảng khi chạy ứng dụng
- ✅ Đồng bộ cấu trúc database với code
- ✅ Dễ dàng triển khai trên môi trường mới

---

## 📥 Cài đặt XAMPP

### Bước 1: Tải XAMPP
1. Truy cập trang chủ: [https://www.apachefriends.org/](https://www.apachefriends.org/)
2. Tải phiên bản phù hợp với hệ điều hành của bạn (Windows/Mac/Linux)
3. Khuyến nghị: Tải phiên bản **XAMPP 8.x** trở lên

### Bước 2: Cài đặt
1. Chạy file cài đặt vừa tải về
2. Chọn các thành phần cần cài:
   - ✅ **MySQL** (bắt buộc)
   - ✅ **phpMyAdmin** (để quản lý database qua giao diện web)
   - ⚠️ Apache, PHP (tùy chọn - không cần thiết cho dự án này)
3. Chọn thư mục cài đặt (mặc định: `C:\xampp`)
4. Hoàn tất cài đặt

---

## 🚀 Khởi động MySQL

### Cách 1: Sử dụng XAMPP Control Panel
1. Mở **XAMPP Control Panel**
2. Tìm dòng **MySQL**
3. Nhấn nút **Start** bên cạnh MySQL
4. Khi thành công, nút sẽ chuyển sang màu xanh và hiển thị **Stop**

### Cách 2: Khởi động tự động
1. Trong XAMPP Control Panel, nhấn **Config** (góc phải trên)
2. Chọn tab **Autostart of modules**
3. Tích chọn **MySQL**
4. Nhấn **Save**

### Kiểm tra MySQL đã chạy
- Mở trình duyệt web
- Truy cập: [http://localhost/phpmyadmin](http://localhost/phpmyadmin)
- Nếu thấy giao diện phpMyAdmin → MySQL đã chạy thành công ✅

---

## 🔄 Cấu hình Database (Tự động - Code First)

### ✨ Phương pháp khuyến nghị

Dự án đã được cấu hình để **tự động tạo database và bảng** khi chạy lần đầu tiên!

### Các bước thực hiện:

#### 1. Đảm bảo MySQL đang chạy
```
✓ Mở XAMPP Control Panel
✓ Start MySQL
```

#### 2. Kiểm tra thông tin kết nối
Mở file `src/database/DatabaseConnection.java` và xác nhận:
```java
private static final String USERNAME = "root";        // Username mặc định
private static final String PASSWORD = "";            // Password mặc định (để trống)
```

⚠️ **Lưu ý:** Nếu bạn đã đặt password cho MySQL, hãy thay đổi giá trị `PASSWORD`

#### 3. Chạy ứng dụng
1. Mở dự án trong NetBeans
2. Nhấn **F6** hoặc **Run Project**
3. Quan sát console, bạn sẽ thấy:

```
✓ Database 'quanlysinhvien' đã sẵn sàng!
✓ Bảng 'SinhVien' đã sẵn sàng!
✓ Đã thêm dữ liệu mẫu!
✓ Khởi tạo database hoàn tất!
✓ Kết nối database thành công!
```

#### 4. Xác nhận kết quả
- Truy cập [http://localhost/phpmyadmin](http://localhost/phpmyadmin)
- Bạn sẽ thấy database `quanlysinhvien` với bảng `SinhVien` đã được tạo
- Bảng đã có sẵn 3 sinh viên mẫu

### 🎉 Hoàn tất!
Không cần làm gì thêm. Ứng dụng sẽ tự động:
- Tạo database nếu chưa có
- Tạo bảng nếu chưa có
- Thêm dữ liệu mẫu nếu bảng rỗng

---

## 🛠️ Cấu hình Database (Thủ công - qua phpMyAdmin)

### Khi nào cần dùng phương pháp này?
- Muốn kiểm soát hoàn toàn cấu trúc database
- Cần import dữ liệu từ file SQL có sẵn
- Gặp lỗi với phương pháp tự động

### Bước 1: Truy cập phpMyAdmin
1. Mở trình duyệt
2. Truy cập: [http://localhost/phpmyadmin](http://localhost/phpmyadmin)

### Bước 2: Tạo Database
1. Nhấn tab **Databases** ở thanh menu trên
2. Trong mục **Create database**:
   - Nhập tên: `quanlysinhvien`
   - Chọn Collation: `utf8mb4_unicode_ci`
3. Nhấn **Create**

### Bước 3: Tạo Bảng bằng SQL
1. Chọn database `quanlysinhvien` vừa tạo ở sidebar bên trái
2. Nhấn tab **SQL** ở thanh menu trên
3. Dán đoạn SQL sau:

```sql
-- Tạo bảng SinhVien
CREATE TABLE IF NOT EXISTS SinhVien (
    MaSV VARCHAR(20) PRIMARY KEY,
    HoTen VARCHAR(100) NOT NULL,
    Lop VARCHAR(50) NOT NULL,
    GPA FLOAT CHECK (GPA >= 0.0 AND GPA <= 4.0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Thêm dữ liệu mẫu
INSERT INTO SinhVien (MaSV, HoTen, Lop, GPA) VALUES
('SV001', 'Nguyen Van A', 'D21CQCN01-B', 3.5),
('SV002', 'Tran Thi B', 'D21CQCN02-B', 3.8),
('SV003', 'Le Van C', 'D21CQCN01-B', 3.2);
```

4. Nhấn **Go** để thực thi

### Bước 4: Xác nhận
- Nhấn tab **Structure** để xem cấu trúc bảng
- Nhấn tab **Browse** để xem dữ liệu

---

## ⚠️ Xử lý Lỗi Thường Gặp

### 1. MySQL không khởi động được

**Triệu chứng:**
```
Error: MySQL shutdown unexpectedly
```

**Nguyên nhân & Giải pháp:**

#### A. Port 3306 bị chiếm dụng
```bash
# Kiểm tra port 3306
netstat -ano | findstr :3306
```
**Giải pháp:**
- Đóng ứng dụng đang dùng port 3306
- Hoặc đổi port MySQL trong XAMPP:
  1. XAMPP Control Panel → MySQL → Config → my.ini
  2. Tìm `port=3306` và đổi thành `port=3307`
  3. Lưu file và restart MySQL
  4. Cập nhật URL trong code: `jdbc:mysql://localhost:3307/...`

#### B. Lỗi file my.ini
1. Backup file `C:\xampp\mysql\data\` (toàn bộ thư mục)
2. Xóa file `ibdata1` trong `C:\xampp\mysql\data\`
3. Restart MySQL

### 2. Không tìm thấy MySQL JDBC Driver

**Triệu chứng:**
```
✗ Không tìm thấy MySQL JDBC Driver!
ClassNotFoundException: com.mysql.cj.jdbc.Driver
```

**Giải pháp:**
1. Kiểm tra file `mysql-connector-java-8.x.x.jar` trong thư mục `lib/`
2. Nếu chưa có:
   - Tải từ: [https://dev.mysql.com/downloads/connector/j/](https://dev.mysql.com/downloads/connector/j/)
   - Chọn **Platform Independent**
   - Giải nén và copy file `.jar` vào thư mục `lib/`
3. Trong NetBeans:
   - Right-click project → **Properties**
   - **Libraries** → **Add JAR/Folder**
   - Chọn file `mysql-connector-java-8.x.x.jar`

### 3. Lỗi kết nối database

**Triệu chứng:**
```
✗ Lỗi kết nối database!
SQLException: Access denied for user 'root'@'localhost'
```

**Giải pháp:**

#### A. Kiểm tra Username/Password
1. Mở phpMyAdmin: [http://localhost/phpmyadmin](http://localhost/phpmyadmin)
2. Nếu yêu cầu đăng nhập:
   - Username mặc định: `root`
   - Password mặc định: để trống
3. Nếu đã đặt password:
   - Cập nhật trong `DatabaseConnection.java`:
   ```java
   private static final String PASSWORD = "your_password_here";
   ```

#### B. Reset password MySQL
1. Mở file `C:\xampp\phpMyAdmin\config.inc.php`
2. Tìm dòng:
   ```php
   $cfg['Servers'][$i]['password'] = '';
   ```
3. Nếu có password, hãy cập nhật vào code

### 4. Database đã tồn tại nhưng ứng dụng không kết nối được

**Giải pháp:**
1. Xác nhận MySQL đang chạy
2. Kiểm tra tên database trong code khớp với database thực tế
3. Test kết nối qua phpMyAdmin
4. Kiểm tra firewall có chặn port 3306 không

### 5. Lỗi charset/encoding tiếng Việt

**Triệu chứng:**
- Tiếng Việt hiển thị sai ký tự (???, □□□)

**Giải pháp:**
1. Trong phpMyAdmin, chọn database `quanlysinhvien`
2. Tab **Operations** → **Collation** → chọn `utf8mb4_unicode_ci`
3. Tab **SQL** và chạy:
```sql
ALTER TABLE SinhVien CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

---

## 📞 Hỗ Trợ Thêm

### Kiểm tra phiên bản MySQL
```sql
SELECT VERSION();
```
Chạy lệnh này trong phpMyAdmin (tab SQL)

### Xem tất cả databases
```sql
SHOW DATABASES;
```

### Xem cấu trúc bảng
```sql
DESCRIBE SinhVien;
```

### Backup database
1. Chọn database `quanlysinhvien` trong phpMyAdmin
2. Tab **Export**
3. Chọn **Quick** hoặc **Custom**
4. Nhấn **Go** để tải file `.sql`

### Restore database
1. Chọn database trong phpMyAdmin
2. Tab **Import**
3. Chọn file `.sql`
4. Nhấn **Go**

---

## 🎓 Tổng Kết

### Quy trình khuyến nghị:
1. ✅ Cài đặt XAMPP
2. ✅ Khởi động MySQL
3. ✅ Chạy ứng dụng (database tự động được tạo)
4. ✅ Bắt đầu phát triển!

### Lợi ích của Code First:
- 🚀 Triển khai nhanh trên máy mới
- 🔄 Đồng bộ cấu trúc database với code
- 🛡️ Giảm lỗi do cấu hình thủ công
- 📦 Dễ dàng version control

---

**Chúc bạn code vui vẻ! 🎉**
