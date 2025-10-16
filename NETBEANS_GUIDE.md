# HƯỚNG DẪN MỞ VÀ SỬ DỤNG PROJECT TRONG APACHE NETBEANS

## 🚀 Mở Project trong NetBeans

### Bước 1: Cài đặt Apache NetBeans
- Download từ: https://netbeans.apache.org/download/
- Cài đặt phiên bản 12.0 trở lên
- Đảm bảo đã cài Java JDK 8 trở lên

### Bước 2: Mở Project
1. Khởi động **Apache NetBeans IDE**
2. Click menu **File** → **Open Project** (hoặc Ctrl+Shift+O)
3. Duyệt đến thư mục `d:\Study\PTIT\SEM2\OOP\BTL\Code`
4. Bạn sẽ thấy icon project ☕ **QuanLySinhVien**
5. Click **Open Project**

### Bước 3: Cấu hình MySQL Connector
1. Download MySQL Connector/J từ: https://dev.mysql.com/downloads/connector/j/
2. Chọn **Platform Independent** → Download file ZIP
3. Giải nén và tìm file `mysql-connector-java-8.0.xx.jar`
4. Copy file này vào thư mục `Code/lib/`
5. Trong NetBeans:
   - Chuột phải vào project **QuanLySinhVien**
   - Chọn **Properties**
   - Chọn **Libraries** trong menu bên trái
   - Click **Add JAR/Folder**
   - Chọn file `mysql-connector-java-8.0.xx.jar` trong thư mục `lib/`
   - Click **OK**

### Bước 4: Cấu hình Database
1. Mở MySQL Workbench hoặc MySQL Command Line
2. Chạy script `database.sql`:
   ```sql
   source d:/Study/PTIT/SEM2/OOP/BTL/Code/database.sql
   ```
3. Mở file `src/database/DatabaseConnection.java`
4. Chỉnh sửa thông tin kết nối:
   ```java
   private static final String PASSWORD = "your_mysql_password";
   ```

### Bước 5: Chạy Project
1. Nhấn **F6** hoặc click nút ▶️ **Run Project** trên toolbar
2. Hoặc chuột phải vào project → **Run**

## 🎨 CHỈNH SỬA GIAO DIỆN BẰNG KÉO THẢ

### Mở GUI Designer
1. Trong project explorer, mở package **view**
2. Double-click file `SinhVienForm.java`
3. Ở cuối cửa sổ editor, bạn sẽ thấy 2 tabs:
   - **Source**: Xem code Java
   - **Design**: Thiết kế giao diện bằng kéo thả
4. Click tab **Design**

### Sử dụng Palette (Bảng công cụ)
Nếu không thấy Palette, vào **Window** → **Palette**

Các components thường dùng:
- **Swing Controls**: JButton, JTextField, JLabel, JTextArea
- **Swing Containers**: JPanel, JScrollPane
- **Swing Menus**: JMenuBar, JMenu, JMenuItem
- **Swing Windows**: JFrame, JDialog

### Kéo thả Components
1. Chọn component từ Palette (VD: JButton)
2. Click vào vị trí muốn đặt trên form
3. Component sẽ được thêm vào form

### Chỉnh sửa Properties
1. Click chọn component trên form
2. Cửa sổ **Properties** sẽ hiển thị các thuộc tính
3. Các properties quan trọng:
   - **Variable Name**: Tên biến (VD: btnThem, txtMaSV)
   - **text**: Nội dung hiển thị
   - **font**: Font chữ
   - **foreground**: Màu chữ
   - **background**: Màu nền
   - **enabled**: Bật/tắt component

### Thêm Event Handler
1. Click chọn component (VD: JButton)
2. Chuột phải → **Events** → **Action** → **actionPerformed**
3. NetBeans tự động tạo method handler:
   ```java
   private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {
       // Viết code xử lý tại đây
   }
   ```

### Layout Manager
NetBeans sử dụng **GroupLayout** mặc định (tự động sắp xếp):
- Click icon 🔧 trên toolbar Design để chọn layout khác
- **Free Design**: Kéo thả tự do
- **GridBagLayout**: Sắp xếp theo lưới
- **BorderLayout**: Chia 5 vùng (North, South, East, West, Center)

## ⚙️ CÁC THAO TÁC NÂNG CAO

### Build Project
- **Clean**: Xóa các file đã compile
  - Chuột phải project → **Clean**
- **Build**: Compile toàn bộ project
  - Chuột phải project → **Build**
  - Hoặc nhấn **Shift + F11**

### Tạo file JAR
1. Chuột phải project → **Clean and Build**
2. File JAR sẽ được tạo trong thư mục `dist/`
3. Chạy file JAR:
   ```cmd
   java -jar dist/QuanLySinhVien.jar
   ```

### Debug Application
1. Đặt breakpoint: Click vào số dòng trong editor
2. Nhấn **Ctrl + F5** để chạy Debug
3. Sử dụng toolbar Debug:
   - **F8**: Step Over (chạy qua dòng tiếp theo)
   - **F7**: Step Into (vào trong method)
   - **Ctrl + F7**: Step Out (thoát khỏi method)

### Database Services
NetBeans hỗ trợ kết nối trực tiếp đến MySQL:
1. Mở tab **Services** (Ctrl + 5)
2. Chuột phải **Databases** → **New Connection**
3. Chọn **MySQL (Connector/J driver)**
4. Nhập thông tin:
   - Host: localhost
   - Port: 3306
   - Database: quanlysinhvien
   - Username: root
   - Password: your_password
5. Test Connection → OK
6. Bạn có thể xem/chỉnh sửa dữ liệu trực tiếp trong NetBeans

## 📁 CẤU TRÚC FILE NETBEANS

### Các file quan trọng:
- **nbproject/**: Thư mục cấu hình NetBeans
  - `project.xml`: Metadata của project
  - `project.properties`: Cấu hình build
  - `build-impl.xml`: Script Ant build
- **build.xml**: Ant build script chính
- **manifest.mf**: Manifest cho file JAR
- **src/**: Source code
- **lib/**: External libraries (MySQL Connector)
- **build/**: Compiled classes (tự động tạo)
- **dist/**: Distribution files (tự động tạo)

### File .form
- Mỗi JFrame/JDialog có 2 files:
  - `.java`: Source code
  - `.form`: GUI metadata (XML)
- **Không xóa** file `.form`
- NetBeans sử dụng file `.form` để hiển thị GUI Designer

## ⚠️ LƯU Ý QUAN TRỌNG

### ❌ KHÔNG NÊN:
1. **Không sửa code** trong vùng `// <editor-fold>` của file Java
2. **Không xóa** file `.form`
3. **Không sửa trực tiếp** file XML trong `nbproject/`
4. **Không commit** thư mục `build/` và `dist/` lên Git

### ✅ NÊN:
1. **Chỉnh sửa giao diện** qua tab Design
2. **Viết business logic** bên ngoài vùng Generated Code
3. **Backup project** trước khi thay đổi lớn
4. **Commit** file `.form` cùng với file `.java`

## 🐛 XỬ LÝ LỖI

### Lỗi: "Cannot find symbol" hoặc compile error
- **Giải pháp**: Clean and Build project (Shift + F11)

### Lỗi: "Driver not found"
- **Giải pháp**: Kiểm tra MySQL Connector trong Libraries

### Lỗi: "Connection refused"
- **Giải pháp**: 
  - Kiểm tra MySQL Server đang chạy
  - Kiểm tra thông tin trong `DatabaseConnection.java`

### Không thấy tab Design
- **Giải pháp**: 
  - Đảm bảo file có phần `// <editor-fold>` Generated Code
  - Đảm bảo có file `.form` cùng tên

### Giao diện bị lỗi sau khi chỉnh sửa
- **Giải pháp**: 
  - Ctrl + Z để undo
  - Hoặc restore từ Git
  - Trong trường hợp xấu nhất, xóa phần Generated Code và dùng Design tab để tạo lại

## 📚 TÀI LIỆU THAM KHẢO

- NetBeans GUI Builder: https://netbeans.apache.org/kb/docs/java/quickstart-gui.html
- Java Swing Tutorial: https://docs.oracle.com/javase/tutorial/uiswing/
- JDBC Tutorial: https://docs.oracle.com/javase/tutorial/jdbc/

## 💡 MẸO

1. **Keyboard Shortcuts**:
   - `Ctrl + Space`: Auto-complete
   - `Alt + Insert`: Generate code (Constructor, Getter/Setter)
   - `Ctrl + Shift + I`: Fix imports
   - `Ctrl + Shift + F`: Format code
   - `F6`: Run project
   - `Shift + F11`: Clean and Build

2. **Tổ chức code tốt hơn**:
   - Tách business logic ra khỏi GUI code
   - Sử dụng các method riêng cho mỗi chức năng
   - Comment code rõ ràng

3. **Testing**:
   - Test từng chức năng sau khi code
   - Kiểm tra validation và error handling
   - Test với dữ liệu edge cases

---

**Chúc bạn thành công với project! 🎉**
