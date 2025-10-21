-- =====================================================
-- SCRIPT TẠO DATABASE - QUẢN LÝ SINH VIÊN
-- =====================================================
-- LƯU Ý: File này CHỈ dùng cho mục đích tham khảo hoặc tạo thủ công
-- 
-- ✨ DỰ ÁN SỬ DỤNG CODE FIRST APPROACH:
-- Khi chạy ứng dụng, database và bảng sẽ tự động được tạo!
-- Bạn KHÔNG CẦN chạy file SQL này thủ công.
-- 
-- Tuy nhiên, nếu muốn tạo database thủ công, bạn có thể:
-- 1. Mở phpMyAdmin: http://localhost/phpmyadmin
-- 2. Chọn tab SQL
-- 3. Copy và paste toàn bộ nội dung file này
-- 4. Nhấn Go
-- =====================================================

-- Tạo database
CREATE DATABASE IF NOT EXISTS quanlysinhvien
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE quanlysinhvien;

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

-- Xem dữ liệu
SELECT * FROM SinhVien;

-- =====================================================
-- THÔNG TIN BẢNG
-- =====================================================
-- Tên bảng: SinhVien
-- Mô tả: Lưu trữ thông tin sinh viên
-- 
-- Cấu trúc:
-- - MaSV    : Mã sinh viên (Primary Key)
-- - HoTen   : Họ và tên sinh viên
-- - Lop     : Lớp sinh viên
-- - GPA     : Điểm trung bình (0.0 - 4.0)
-- 
-- Engine: InnoDB (hỗ trợ transactions và foreign keys)
-- Charset: utf8mb4 (hỗ trợ đầy đủ Unicode, bao gồm emoji)
-- Collate: utf8mb4_unicode_ci (so sánh không phân biệt hoa thường)
-- =====================================================

