# QUICK START - Mở project trong NetBeans

## Bước 1: Mở NetBeans
- File → Open Project
- Chọn thư mục `Code`
- Click **Open Project**

## Bước 2: Thêm MySQL Connector
1. Download MySQL Connector/J: https://dev.mysql.com/downloads/connector/j/
2. Copy file `.jar` vào thư mục `lib/`
3. Chuột phải project → Properties → Libraries → Add JAR/Folder
4. Chọn file jar vừa copy

## Bước 3: Cấu hình Database
1. Chạy file `database.sql` trong MySQL
2. Mở `src/database/DatabaseConnection.java`
3. Sửa `PASSWORD = "your_password"`

## Bước 4: Chạy
- Nhấn **F6** hoặc click nút ▶️ Run

## 🎨 Chỉnh sửa giao diện
1. Mở `src/view/SinhVienForm.java`
2. Click tab **Design** ở cuối cửa sổ
3. Kéo thả components từ Palette
4. Chỉnh sửa properties trong cửa sổ Properties

---

📖 **Chi tiết**: Xem file `NETBEANS_GUIDE.md` và `README.md`
