import java.util.HashMap;

// Class QuanLyHocSinh - Quản lý danh sách học sinh
public class QuanLyHocSinh {
    private HashMap<String, HocSinh> DSHocSinh;
    
    // Constructor
    public QuanLyHocSinh() {
        this.DSHocSinh = new HashMap<>();
    }
    
    // Thêm học sinh
    public void themHocSinh(HocSinh hocSinh) {
        if (hocSinh != null && hocSinh.getMaNguoiDung() != null) {
            DSHocSinh.put(hocSinh.getMaNguoiDung(), hocSinh);
            System.out.println("Đã thêm học sinh: " + hocSinh.getHo() + " " + hocSinh.getTen());
        }
    }
    
    // Hiển thị danh sách học sinh
    public void hienThiHocSinh() {
        System.out.println("\n=== DANH SÁCH HỌC SINH ===");
        if (DSHocSinh.isEmpty()) {
            System.out.println("Danh sách trống!");
        } else {
            for (HocSinh hs : DSHocSinh.values()) {
                System.out.println(hs);
            }
        }
    }
    
    // Xóa học sinh
    public void xoaHocSinh(String maNguoiDung) {
        if (DSHocSinh.remove(maNguoiDung) != null) {
            System.out.println("Đã xóa học sinh: " + maNguoiDung);
        } else {
            System.out.println("Không tìm thấy học sinh: " + maNguoiDung);
        }
    }
    
    // Tìm học sinh
    public HocSinh timHocSinh(String maNguoiDung) {
        HocSinh hocSinh = DSHocSinh.get(maNguoiDung);
        if (hocSinh != null) {
            System.out.println("Tìm thấy: " + hocSinh);
        } else {
            System.out.println("Không tìm thấy học sinh: " + maNguoiDung);
        }
        return hocSinh;
    }
    
    // Cập nhật học sinh (thay thế toàn bộ)
    public void capNhatHocSinh(String maNguoiDung, HocSinh hocSinhMoi) {
        if (DSHocSinh.containsKey(maNguoiDung)) {
            DSHocSinh.put(maNguoiDung, hocSinhMoi);
            System.out.println("Đã cập nhật học sinh: " + maNguoiDung);
        } else {
            System.out.println("Không tìm thấy học sinh để cập nhật: " + maNguoiDung);
        }
    }
    
    // Cập nhật từng thuộc tính
    public void capNhatTen(String maNguoiDung, String ho, String ten) {
        HocSinh hs = DSHocSinh.get(maNguoiDung);
        if (hs != null) {
            hs.setHo(ho);
            hs.setTen(ten);
            System.out.println("Đã cập nhật tên học sinh: " + maNguoiDung);
        } else {
            System.out.println("Không tìm thấy học sinh: " + maNguoiDung);
        }
    }
    
    public void capNhatLop(String maNguoiDung, String lop, String maLop) {
        HocSinh hs = DSHocSinh.get(maNguoiDung);
        if (hs != null) {
            hs.setLop(lop);
            hs.setMaLop(maLop);
            System.out.println("Đã cập nhật lớp học sinh: " + maNguoiDung);
        } else {
            System.out.println("Không tìm thấy học sinh: " + maNguoiDung);
        }
    }
    
    // Kiểm tra tồn tại
    public boolean tonTai(String maNguoiDung) {
        return DSHocSinh.containsKey(maNguoiDung);
    }
    
    // Đếm số lượng
    public int demSoLuong() {
        return DSHocSinh.size();
    }
    
    // Tìm học sinh theo lớp
    public void timHocSinhTheoLop(String maLop) {
        System.out.println("\n=== HỌC SINH LỚP: " + maLop + " ===");
        boolean found = false;
        for (HocSinh hs : DSHocSinh.values()) {
            if (hs.getMaLop().equals(maLop)) {
                System.out.println(hs);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không có học sinh nào trong lớp: " + maLop);
        }
    }
    
    // Getter
    public HashMap<String, HocSinh> getDSHocSinh() {
        return DSHocSinh;
    }
}

