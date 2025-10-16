-- Tạo database
CREATE DATABASE IF NOT EXISTS quanlysinhvien;
USE quanlysinhvien;

-- Tạo bảng SinhVien
CREATE TABLE IF NOT EXISTS SinhVien (
    MaSV VARCHAR(20) PRIMARY KEY,
    HoTen VARCHAR(100) NOT NULL,
    Lop VARCHAR(50) NOT NULL,
    GPA FLOAT CHECK (GPA >= 0.0 AND GPA <= 4.0)
);

-- Thêm dữ liệu mẫu
INSERT INTO SinhVien (MaSV, HoTen, Lop, GPA) VALUES
('SV001', 'Nguyen Van A', 'D21CQCN01-B', 3.5),
('SV002', 'Tran Thi B', 'D21CQCN02-B', 3.8),
('SV003', 'Le Van C', 'D21CQCN01-B', 3.2);

-- Xem dữ liệu
SELECT * FROM SinhVien;
