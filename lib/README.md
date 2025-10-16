# Thư mục Libraries

## ⚠️ Quan trọng: Bạn cần thêm MySQL Connector/J vào đây!

### Cách tải và cài đặt:

1. **Download MySQL Connector/J**
   - Truy cập: https://dev.mysql.com/downloads/connector/j/
   - Chọn **Platform Independent**
   - Click **Download** (không cần đăng ký, click "No thanks, just start my download")

2. **Giải nén và copy**
   - Giải nén file ZIP đã tải
   - Tìm file `mysql-connector-java-8.0.XX.jar` (hoặc phiên bản mới nhất)
   - **Copy file này vào thư mục `lib/` này**

3. **Thêm vào NetBeans**
   - Mở project trong NetBeans
   - Chuột phải vào tên project → **Properties**
   - Chọn **Libraries** → Click **Add JAR/Folder**
   - Chọn file `mysql-connector-java-8.0.XX.jar` trong thư mục này
   - Click **OK**

4. **Kiểm tra**
   - Sau khi thêm, trong tab **Projects**, mở node **Libraries**
   - Bạn sẽ thấy `mysql-connector-java-8.0.XX.jar`

### File cần có trong thư mục này:
```
lib/
└── mysql-connector-java-8.0.XX.jar  ← Bạn cần thêm file này!
```

### Lưu ý:
- File jar này **KHÔNG** được commit lên Git (do kích thước lớn)
- Mỗi người clone project cần tự download và thêm vào
- Phiên bản khuyến nghị: **8.0.33** trở lên
