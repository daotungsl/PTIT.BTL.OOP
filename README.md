# ỨNG DỤNG QUẢN LÝ SINH VIÊN - JDBC

Ứng dụng quản lý sinh viên sử dụng Java Swing và JDBC kết nối với MySQL Database.

**✨ Đặc biệt: Project có thể mở trong Apache NetBeans với giao diện kéo thả!**

## 📚 Tài liệu hướng dẫn

- **[QUICKSTART.md](QUICKSTART.md)** - ⚡ Hướng dẫn nhanh 5 phút để bắt đầu
- **[XAMPP_SETUP.md](XAMPP_SETUP.md)** - 🔧 Hướng dẫn cài đặt XAMPP và tự động tạo database
- **[CODE_FIRST_EXPLAINED.md](CODE_FIRST_EXPLAINED.md)** - 📖 Giải thích chi tiết về Code First approach
- **[NETBEANS_GUIDE.md](NETBEANS_GUIDE.md)** - 🎨 Hướng dẫn chi tiết sử dụng NetBeans GUI Designer
- **[PROJECT_SUMMARY.md](PROJECT_SUMMARY.md)** - 📊 Tổng kết project và checklist
- **[UI_DESIGN.md](UI_DESIGN.md)** - 🖼️ Mô tả giao diện và tương tác
- **[README.md](README.md)** - 📘 File này - Hướng dẫn tổng quan

## 📋 Yêu cầu hệ thống

- **Java JDK**: 8 trở lên
- **MySQL Server**: 5.7 trở lên (khuyến nghị dùng XAMPP)
- **MySQL Connector/J**: 8.0 trở lên (JDBC Driver)

## ✨ Tính năng Code First

**Ưu điểm lớn nhất của project này:**
- 🚀 **Không cần tạo database thủ công** - Chỉ cần cài XAMPP và khởi động MySQL
- 🔄 **Tự động tạo database và bảng** khi chạy ứng dụng lần đầu
- 📦 **Tự động thêm dữ liệu mẫu** nếu bảng rỗng
- ✅ **Triển khai nhanh** trên bất kỳ máy tính nào có MySQL

👉 **Xem hướng dẫn chi tiết tại: [XAMPP_SETUP.md](XAMPP_SETUP.md)**

## 📂 Cấu trúc thư mục

```
Code/
├── nbproject/                    # NetBeans project configuration
│   ├── project.xml              # Project metadata
│   ├── project.properties       # Build properties
│   └── build-impl.xml           # Ant build script
├── src/                         # Source code
│   ├── database/
│   │   └── DatabaseConnection.java   # Quản lý kết nối CSDL
│   ├── model/
│   │   └── SinhVien.java            # Entity class
│   ├── dao/
│   │   └── SinhVienDAO.java         # Data Access Object
│   └── view/
│       ├── SinhVienForm.java        # GUI Form (Java code)
│       └── SinhVienForm.form        # GUI Form (NetBeans Designer)
├── lib/                         # External libraries
│   └── mysql-connector-java-*.jar   # MySQL JDBC Driver
├── build/                       # Compiled files (auto-generated)
├── dist/                        # Distribution JAR (auto-generated)
├── build.xml                    # Ant build configuration
├── manifest.mf                  # JAR manifest
├── database.sql                 # Script tạo database và bảng
└── README.md                    # Documentation
```

## 🚀 Hướng dẫn cài đặt

### 🎯 Phương pháp 1: Sử dụng XAMPP (Khuyến nghị - Dễ nhất)

1. **Cài đặt XAMPP**
   - Download từ: https://www.apachefriends.org/
   - Cài đặt và khởi động MySQL trong XAMPP Control Panel

2. **Chạy ứng dụng - Database tự động được tạo!**
   - Không cần tạo database thủ công
   - Không cần chạy file SQL
   - Mọi thứ được xử lý tự động

3. **Cấu hình (nếu cần)**
   - Mở `src/database/DatabaseConnection.java`
   - Kiểm tra username (mặc định: `root`) và password (mặc định: để trống)

👉 **Xem hướng dẫn chi tiết: [XAMPP_SETUP.md](XAMPP_SETUP.md)**

### 🛠️ Phương pháp 2: Tạo Database thủ công

#### Bước 1: Cài đặt MySQL Server

1. Download và cài đặt MySQL Server từ: https://dev.mysql.com/downloads/mysql/
2. Ghi nhớ username và password của MySQL (mặc định username: `root`)

#### Bước 2: Tạo Database (Tùy chọn - Không bắt buộc)

**Cách 1: Để ứng dụng tự tạo (Khuyến nghị)**
- Bỏ qua bước này, ứng dụng sẽ tự động tạo khi chạy

**Cách 2: Tạo thủ công bằng SQL**
1. Mở MySQL Command Line hoặc MySQL Workbench
2. Chạy file `database.sql`:
   ```sql
   source e:/2025/4.PTIT/SEM2/OOP/Code/PTIT.BTL.OOP/database.sql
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

#### Sử dụng Apache NetBeans (Khuyến nghị - Có giao diện kéo thả):

1. **Mở NetBeans IDE**
2. **File → Open Project**
3. Chọn thư mục `Code` (thư mục chứa file `build.xml`)
4. Click **Open Project**
5. Download MySQL Connector/J từ: https://dev.mysql.com/downloads/connector/j/
6. Copy file `mysql-connector-java-8.0.xx.jar` vào thư mục `lib/`
7. Chuột phải vào project → **Properties** → **Libraries** → **Add JAR/Folder**
8. Chọn file jar trong thư mục `lib/` (nếu chưa tự động thêm)
9. Nhấn **F6** hoặc Click nút ▶️ **Run Project**

**Chỉnh sửa giao diện bằng kéo thả:**
- Mở file `SinhVienForm.java` trong package `view`
- NetBeans sẽ hiển thị tab **Design** và **Source**
- Click tab **Design** để kéo thả các components
- Các thay đổi sẽ tự động được lưu vào file `.form`

#### Sử dụng Command Line:

```bash
# Di chuyển đến thư mục Code
cd "d:\Study\PTIT\SEM2\OOP\BTL\Code"

# Build bằng Ant
ant compile

# Chạy ứng dụng
ant run

# Hoặc tạo file JAR
ant jar
java -jar dist/QuanLySinhVien.jar
```

#### Sử dụng IDE khác (Eclipse/IntelliJ):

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
- **NetBeans GUI Designer**: Thiết kế giao diện bằng kéo thả
- **JDBC (Java Database Connectivity)**: Kết nối và thao tác với MySQL
- **MySQL**: Hệ quản trị cơ sở dữ liệu
- **DAO Pattern**: Tách biệt logic truy cập dữ liệu
- **Apache Ant**: Build automation tool

## 📝 Lưu ý

1. Đảm bảo MySQL Server đang chạy trước khi khởi động ứng dụng
2. Kiểm tra thông tin kết nối (URL, username, password) trong `DatabaseConnection.java`
3. Đảm bảo MySQL Connector/J được thêm vào thư mục `lib/`
4. GPA chỉ nhận giá trị từ 0.0 đến 4.0
5. **Quan trọng**: Khi chỉnh sửa giao diện trong NetBeans, sử dụng tab **Design**. Không tự ý sửa code trong vùng `<editor-fold>` (Generated Code)

## 🎨 Chỉnh sửa giao diện trong NetBeans

1. Mở `SinhVienForm.java` trong NetBeans
2. Click tab **Design** ở cuối cửa sổ
3. Kéo thả components từ Palette (JButton, JTextField, JLabel, etc.)
4. Chỉnh sửa properties trong cửa sổ Properties
5. NetBeans tự động tạo code và lưu vào file `.form`
6. **Không sửa code** trong phần `// <editor-fold defaultstate="collapsed" desc="Generated Code">`

## ❓ Xử lý lỗi thường gặp

### Lỗi: "ClassNotFoundException: com.mysql.cj.jdbc.Driver"
- **Nguyên nhân**: Chưa thêm MySQL Connector/J vào classpath
- **Giải pháp**: Download và thêm file jar vào project

### Lỗi: "SQLException: Access denied for user"
- **Nguyên nhân**: Sai username hoặc password MySQL
- **Giải pháp**: Kiểm tra lại thông tin trong `DatabaseConnection.java`

### Lỗi: "Unknown database 'quanlysinhvien'"
- **Nguyên nhân**: MySQL chưa khởi động hoặc lỗi tạo database tự động
- **Giải pháp**: 
  1. Kiểm tra MySQL đã chạy chưa (XAMPP Control Panel)
  2. Khởi động lại ứng dụng - database sẽ tự động được tạo
  3. Nếu vẫn lỗi, tạo thủ công bằng file `database.sql`

### Lỗi: "Port 3306 already in use"
- **Nguyên nhân**: Port MySQL bị ứng dụng khác chiếm dụng
- **Giải pháp**: Xem chi tiết trong [XAMPP_SETUP.md](XAMPP_SETUP.md#xử-lý-lỗi-thường-gặp)

### Hiển thị tiếng Việt bị lỗi (???, □□□)
- **Nguyên nhân**: Encoding không đúng
- **Giải pháp**: Database đã được cấu hình utf8mb4 tự động. Nếu vẫn lỗi, xem hướng dẫn trong [XAMPP_SETUP.md](XAMPP_SETUP.md#5-lỗi-charsetencoding-tiếng-việt)

## 👨‍💻 Tác giả

Sinh viên PTIT - Học phần OOP - Semester 2

## 📄 License

Dự án học tập - Sử dụng tự do cho mục đích giáo dục
