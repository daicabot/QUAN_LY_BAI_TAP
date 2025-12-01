import java.util.HashMap;

// Class QuanLyGiaoVien - Quản lý danh sách giáo viên
public class QuanLyGiaoVien {
    private HashMap<String, GiaoVien> DSGiaoVien;
    
    // Constructor
    public QuanLyGiaoVien() {
        this.DSGiaoVien = new HashMap<>();
    }
    
    // Thêm giáo viên
    public void themGiaoVien(GiaoVien giaoVien) {
        if (giaoVien != null && giaoVien.getMaNguoiDung() != null) {
            DSGiaoVien.put(giaoVien.getMaNguoiDung(), giaoVien);
            System.out.println("Đã thêm giáo viên: " + giaoVien.getHo() + " " + giaoVien.getTen());
        }
    }
    
    // Hiển thị danh sách giáo viên
    public void hienThiGiaoVien() {
        System.out.println("\n=== DANH SÁCH GIÁO VIÊN ===");
        if (DSGiaoVien.isEmpty()) {
            System.out.println("Danh sách trống!");
        } else {
            for (GiaoVien gv : DSGiaoVien.values()) {
                System.out.println(gv);
            }
        }
    }
    
    // Xóa giáo viên
    public void xoaGiaoVien(String maNguoiDung) {
        if (DSGiaoVien.remove(maNguoiDung) != null) {
            System.out.println("Đã xóa giáo viên: " + maNguoiDung);
        } else {
            System.out.println("Không tìm thấy giáo viên: " + maNguoiDung);
        }
    }
    
    // Tìm giáo viên
    public GiaoVien timGiaoVien(String maNguoiDung) {
        GiaoVien giaoVien = DSGiaoVien.get(maNguoiDung);
        if (giaoVien != null) {
            System.out.println("Tìm thấy: " + giaoVien);
        } else {
            System.out.println("Không tìm thấy giáo viên: " + maNguoiDung);
        }
        return giaoVien;
    }
    
    // Cập nhật giáo viên (thay thế toàn bộ)
    public void capNhatGiaoVien(String maNguoiDung, GiaoVien giaoVienMoi) {
        if (DSGiaoVien.containsKey(maNguoiDung)) {
            DSGiaoVien.put(maNguoiDung, giaoVienMoi);
            System.out.println("Đã cập nhật giáo viên: " + maNguoiDung);
        } else {
            System.out.println("Không tìm thấy giáo viên để cập nhật: " + maNguoiDung);
        }
    }
    
    // Cập nhật từng thuộc tính
    public void capNhatTen(String maNguoiDung, String ho, String ten) {
        GiaoVien gv = DSGiaoVien.get(maNguoiDung);
        if (gv != null) {
            gv.setHo(ho);
            gv.setTen(ten);
            System.out.println("Đã cập nhật tên giáo viên: " + maNguoiDung);
        } else {
            System.out.println("Không tìm thấy giáo viên: " + maNguoiDung);
        }
    }
    
    public void capNhatMonGiangDay(String maNguoiDung, String monGiangDayMoi) {
        GiaoVien gv = DSGiaoVien.get(maNguoiDung);
        if (gv != null) {
            gv.setMonGiangDay(monGiangDayMoi);
            System.out.println("Đã cập nhật môn giảng dạy: " + maNguoiDung);
        } else {
            System.out.println("Không tìm thấy giáo viên: " + maNguoiDung);
        }
    }
    
    // Kiểm tra tồn tại
    public boolean tonTai(String maNguoiDung) {
        return DSGiaoVien.containsKey(maNguoiDung);
    }
    
    // Đếm số lượng
    public int demSoLuong() {
        return DSGiaoVien.size();
    }
    
    // Getter
    public HashMap<String, GiaoVien> getDSGiaoVien() {
        return DSGiaoVien;
    }
}

