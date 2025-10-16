# GIAO DIỆN ỨNG DỤNG

## 📸 Preview

### Form chính
```
┌─────────────────────────────────────────────────────────────────────────┐
│                     QUẢN LÝ SINH VIÊN                                   │
├─────────────────────────────────────────────────────────────────────────┤
│  ┌─ Thông tin sinh viên ──────────────────────────────────────────┐    │
│  │                                                                  │    │
│  │  Mã SV: [____________]        Họ tên: [____________________]   │    │
│  │  Lớp:   [____________]        GPA:    [____________________]   │    │
│  │                                                                  │    │
│  └──────────────────────────────────────────────────────────────────┘    │
│                                                                           │
│  ┌─ Chức năng ─────────────────────────────────────────────────────┐    │
│  │                                                                  │    │
│  │  [Hiển thị] [Thêm] [Cập nhật] [Xóa] [Reset]                   │    │
│  │   (blue)   (green)  (orange)  (red)  (gray)                    │    │
│  └──────────────────────────────────────────────────────────────────┘    │
│                                                                           │
│  ┌─ Danh sách sinh viên ──────────────────────────────────────────┐    │
│  │ ┌─────────┬──────────────────┬──────────────┬──────┐          │    │
│  │ │ Mã SV   │ Họ tên           │ Lớp          │ GPA  │          │    │
│  │ ├─────────┼──────────────────┼──────────────┼──────┤          │    │
│  │ │ SV001   │ Nguyen Van A     │ D21CQCN01-B  │ 3.5  │          │    │
│  │ │ SV002   │ Tran Thi B       │ D21CQCN02-B  │ 3.8  │          │    │
│  │ │ SV003   │ Le Van C         │ D21CQCN01-B  │ 3.2  │          │    │
│  │ └─────────┴──────────────────┴──────────────┴──────┘          │    │
│  │                                                    ▲             │    │
│  │                                                    │             │    │
│  │                                                    ▼             │    │
│  └──────────────────────────────────────────────────────────────────┘    │
└─────────────────────────────────────────────────────────────────────────┘
```

## 🎨 Màu sắc buttons

- **Hiển thị** (btnHienThi): 
  - Background: RGB(100, 149, 237) - Cornflower Blue
  - Foreground: White

- **Thêm** (btnThem): 
  - Background: RGB(60, 179, 113) - Medium Sea Green
  - Foreground: White

- **Cập nhật** (btnCapNhat): 
  - Background: RGB(255, 165, 0) - Orange
  - Foreground: White

- **Xóa** (btnXoa): 
  - Background: RGB(220, 20, 60) - Crimson
  - Foreground: White

- **Reset** (btnReset): 
  - Background: RGB(128, 128, 128) - Gray
  - Foreground: White

## 📐 Kích thước

- **Window**: 900x600 pixels (có thể resize)
- **Buttons**: 120x35 pixels
- **TextFields**: 200 pixels width
- **Table**: Tự động fill theo kích thước form

## 🖱️ Tương tác

### Click vào hàng trong bảng:
```
User click hàng SV001
→ Form tự động điền:
  - Mã SV: SV001
  - Họ tên: Nguyen Van A
  - Lớp: D21CQCN01-B
  - GPA: 3.5
```

### Nút Hiển thị:
```
Click [Hiển thị]
→ Load tất cả sinh viên từ database
→ Hiển thị trong JTable
→ Message: "Đã tải X sinh viên!"
```

### Nút Thêm:
```
Nhập dữ liệu vào form
→ Click [Thêm]
→ Validate dữ liệu:
  ✓ Mã SV không trống
  ✓ Mã SV không trùng
  ✓ Họ tên không trống
  ✓ Lớp không trống
  ✓ GPA trong khoảng 0.0-4.0
→ Thêm vào database
→ Reload bảng
→ Reset form
```

### Nút Cập nhật:
```
Click vào hàng trong bảng để chọn
→ Chỉnh sửa thông tin trong form
→ Click [Cập nhật]
→ Confirm dialog: "Bạn có chắc...?"
→ Update database
→ Reload bảng
→ Reset form
```

### Nút Xóa:
```
Click vào hàng trong bảng để chọn
→ Click [Xóa]
→ Confirm dialog: "Bạn có chắc...?"
→ Delete từ database
→ Reload bảng
→ Reset form
```

### Nút Reset:
```
Click [Reset]
→ Xóa tất cả text fields
→ Bỏ chọn hàng trong bảng
→ Focus vào Mã SV
```

## 🎯 Look and Feel

Application sử dụng **Nimbus Look and Feel** (Java native) để có giao diện đẹp hơn mặc định.

```java
// Trong main method
UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
```

## 📱 Responsive

- Form có thể resize
- Components tự động điều chỉnh theo kích thước cửa sổ
- JTable có scrollbar khi dữ liệu nhiều

## ✨ Chi tiết thiết kế trong NetBeans

### Palette components đã sử dụng:
- **JFrame**: Container chính
- **JPanel** (2): Form panel và Button panel
- **JLabel** (4): Mã SV, Họ tên, Lớp, GPA
- **JTextField** (4): Input fields
- **JButton** (5): 5 nút chức năng
- **JTable**: Hiển thị danh sách
- **JScrollPane**: Wrapper cho JTable

### Layout:
- **Main Layout**: GroupLayout (NetBeans Free Design)
- **Form Panel**: GroupLayout với TitledBorder "Thông tin sinh viên"
- **Button Panel**: GroupLayout với TitledBorder "Chức năng"
- **Table**: Trong JScrollPane với TitledBorder "Danh sách sinh viên"

### Properties quan trọng:
```
txtMaSV.name = "txtMaSV"
txtHoTen.name = "txtHoTen"
txtLop.name = "txtLop"
txtGPA.name = "txtGPA"
table.selectionMode = SINGLE_SELECTION
table.model = DefaultTableModel (4 columns, editable=false)
```

## 🔧 Customization

Để thay đổi giao diện trong NetBeans:
1. Mở **Design** tab
2. Chọn component cần thay đổi
3. Sửa properties trong cửa sổ **Properties**
4. Code sẽ tự động được tạo

### Ví dụ thay đổi màu button:
```
1. Click chọn btnThem
2. Properties → background → Chọn màu mới
3. NetBeans tự động tạo code:
   btnThem.setBackground(new java.awt.Color(R, G, B));
```

---

**💡 Tip**: Để xem design trong NetBeans, cần có cả 2 files:
- `SinhVienForm.java` (code)
- `SinhVienForm.form` (metadata)
