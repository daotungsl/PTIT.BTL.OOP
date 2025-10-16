package model;

/**
 * Class đại diện cho entity Sinh Viên
 */
public class SinhVien {
    private String maSV;
    private String hoTen;
    private String lop;
    private float gpa;
    
    // Constructor mặc định
    public SinhVien() {
    }
    
    // Constructor đầy đủ tham số
    public SinhVien(String maSV, String hoTen, String lop, float gpa) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.lop = lop;
        this.gpa = gpa;
    }
    
    // Getter và Setter
    public String getMaSV() {
        return maSV;
    }
    
    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }
    
    public String getHoTen() {
        return hoTen;
    }
    
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
    
    public String getLop() {
        return lop;
    }
    
    public void setLop(String lop) {
        this.lop = lop;
    }
    
    public float getGpa() {
        return gpa;
    }
    
    public void setGpa(float gpa) {
        this.gpa = gpa;
    }
    
    @Override
    public String toString() {
        return "SinhVien{" +
                "maSV='" + maSV + '\'' +
                ", hoTen='" + hoTen + '\'' +
                ", lop='" + lop + '\'' +
                ", gpa=" + gpa +
                '}';
    }
}
