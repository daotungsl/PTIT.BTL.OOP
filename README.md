# ỨNG DỤNG QUẢN LÝ SINH VIÊN - JDBC

Ứng dụng quản lý sinh viên sử dụng Java Swing và JDBC kết nối với MySQL Database.

## 📋 Yêu cầu hệ thống

- **Java JDK**: 8 trở lên
- **MySQL Server**: 5.7 trở lên
- **MySQL Connector/J**: 8.0 trở lên (JDBC Driver)

## 📂 Cấu trúc thư mục

```
Code/
├── database.sql                  # Script tạo database và bảng
├── src/
│   ├── database/
│   │   └── DatabaseConnection.java   # Quản lý kết nối CSDL
│   ├── model/
│   │   └── SinhVien.java            # Entity class
│   ├── dao/
│   │   └── SinhVienDAO.java         # Data Access Object
│   └── view/
│       └── SinhVienForm.java        # GUI Form
└── README.md
```

## 🚀 Hướng dẫn cài đặt

### Bước 1: Cài đặt MySQL Server

1. Download và cài đặt MySQL Server từ: https://dev.mysql.com/downloads/mysql/
2. Ghi nhớ username và password của MySQL (mặc định username: `root`)

### Bước 2: Tạo Database

1. Mở MySQL Command Line hoặc MySQL Workbench
2. Chạy file `database.sql`:
   ```sql
   source d:/Study/PTIT/SEM2/OOP/BTL/Code/database.sql
   ```
   
   Hoặc copy nội dung file và chạy trực tiếp trong MySQL

### Bước 3: Download MySQL Connector/J

1. Download JDBC Driver từ: https://dev.mysql.com/downloads/connector/j/
2. Giải nén và tìm file `mysql-connector-java-x.x.xx.jar`
3. Copy file jar vào thư mục project hoặc thêm vào classpath

### Bước 4: Cấu hình kết nối Database

Mở file `src/database/DatabaseConnection.java` và chỉnh sửa thông tin kết nối:

```java
private static final String URL = "jdbc:mysql://localhost:3306/quanlysinhvien";
private static final String USERNAME = "root";
private static final String PASSWORD = ""; // Thay bằng password MySQL của bạn
```

### Bước 5: Compile và chạy ứng dụng

#### Sử dụng Command Line:

```bash
# Di chuyển đến thư mục Code
cd "d:\Study\PTIT\SEM2\OOP\BTL\Code"

# Compile (thêm MySQL Connector vào classpath)
javac -cp ".;mysql-connector-java-8.0.xx.jar" -d bin src/model/*.java src/database/*.java src/dao/*.java src/view/*.java

# Chạy ứng dụng
java -cp "bin;mysql-connector-java-8.0.xx.jar" view.SinhVienForm
```

#### Sử dụng IDE (Eclipse/IntelliJ/NetBeans):

1. Import project vào IDE
2. Thêm `mysql-connector-java-x.x.xx.jar` vào Build Path/Libraries
3. Run file `SinhVienForm.java`

## 🎯 Chức năng của ứng dụng

### 1. Hiển thị (Display)
- Hiển thị toàn bộ danh sách sinh viên từ database lên JTable
- Nhấn nút **"Hiển thị"** để load dữ liệu

### 2. Thêm (Add)
- Nhập đầy đủ thông tin: Mã SV, Họ tên, Lớp, GPA
- Nhấn nút **"Thêm"** để thêm sinh viên mới
- **Xử lý lỗi**:
  - Không được bỏ trống các trường
  - Mã SV không được trùng
  - GPA phải từ 0.0 đến 4.0

### 3. Cập nhật (Update)
- Click vào một hàng trong bảng để hiển thị thông tin lên form
- Chỉnh sửa thông tin (không được thay đổi Mã SV)
- Nhấn nút **"Cập nhật"** để lưu thay đổi

### 4. Xóa (Delete)
- Click vào một hàng trong bảng để chọn sinh viên
- Nhấn nút **"Xóa"** để xóa sinh viên
- Xác nhận trước khi xóa

### 5. Reset
- Nhấn nút **"Reset"** để xóa hết dữ liệu trong form
- Bỏ chọn hàng đang chọn trong bảng

## 📊 Cấu trúc Database

### Bảng SinhVien

| Trường | Kiểu dữ liệu | Ràng buộc |
|--------|-------------|-----------|
| MaSV   | VARCHAR(20) | PRIMARY KEY |
| HoTen  | VARCHAR(100)| NOT NULL |
| Lop    | VARCHAR(50) | NOT NULL |
| GPA    | FLOAT       | CHECK (0.0 - 4.0) |

## 🛠️ Công nghệ sử dụng

- **Java Swing**: Xây dựng giao diện người dùng
- **JDBC (Java Database Connectivity)**: Kết nối và thao tác với MySQL
- **MySQL**: Hệ quản trị cơ sở dữ liệu
- **DAO Pattern**: Tách biệt logic truy cập dữ liệu

## 📝 Lưu ý

1. Đảm bảo MySQL Server đang chạy trước khi khởi động ứng dụng
2. Kiểm tra thông tin kết nối (URL, username, password) trong `DatabaseConnection.java`
3. Đảm bảo MySQL Connector/J được thêm vào classpath
4. GPA chỉ nhận giá trị từ 0.0 đến 4.0

## ❓ Xử lý lỗi thường gặp

### Lỗi: "ClassNotFoundException: com.mysql.cj.jdbc.Driver"
- **Nguyên nhân**: Chưa thêm MySQL Connector/J vào classpath
- **Giải pháp**: Download và thêm file jar vào project

### Lỗi: "SQLException: Access denied for user"
- **Nguyên nhân**: Sai username hoặc password MySQL
- **Giải pháp**: Kiểm tra lại thông tin trong `DatabaseConnection.java`

### Lỗi: "Unknown database 'quanlysinhvien'"
- **Nguyên nhân**: Chưa tạo database
- **Giải pháp**: Chạy file `database.sql` trong MySQL

## 👨‍💻 Tác giả

Sinh viên PTIT - Học phần OOP - Semester 2

## 📄 License

Dự án học tập - Sử dụng tự do cho mục đích giáo dục
