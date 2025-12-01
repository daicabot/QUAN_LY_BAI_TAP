import java.util.HashMap;

// Class QuanLyKhoaHoc - Quản lý danh sách khóa học
public class QuanLyKhoaHoc {
    private HashMap<String, KhoaHoc> DSKhoaHoc;
    
    // Constructor
    public QuanLyKhoaHoc() {
        this.DSKhoaHoc = new HashMap<>();
    }
    
    // Thêm khóa học
    public void themKhoaHoc(KhoaHoc khoaHoc) {
        if (khoaHoc != null && khoaHoc.getMaKhoaHoc() != null) {
            DSKhoaHoc.put(khoaHoc.getMaKhoaHoc(), khoaHoc);
            System.out.println("Đã thêm khóa học: " + khoaHoc.getTenKhoaHoc());
        }
    }
    
    // Hiển thị danh sách khóa học
    public void hienThiKhoaHoc() {
        System.out.println("\n=== DANH SÁCH KHÓA HỌC ===");
        if (DSKhoaHoc.isEmpty()) {
            System.out.println("Danh sách trống!");
        } else {
            for (KhoaHoc kh : DSKhoaHoc.values()) {
                System.out.println(kh);
            }
        }
    }
    
    // Xóa khóa học
    public void xoaKhoaHoc(String maKhoaHoc) {
        if (DSKhoaHoc.remove(maKhoaHoc) != null) {
            System.out.println("Đã xóa khóa học: " + maKhoaHoc);
        } else {
            System.out.println("Không tìm thấy khóa học: " + maKhoaHoc);
        }
    }
    
    // Tìm khóa học
    public KhoaHoc timKhoaHoc(String maKhoaHoc) {
        KhoaHoc khoaHoc = DSKhoaHoc.get(maKhoaHoc);
        if (khoaHoc != null) {
            System.out.println("Tìm thấy: " + khoaHoc);
        } else {
            System.out.println("Không tìm thấy khóa học: " + maKhoaHoc);
        }
        return khoaHoc;
    }
    
    // Cập nhật khóa học (thay thế toàn bộ)
    public void capNhatKhoaHoc(String maKhoaHoc, KhoaHoc khoaHocMoi) {
        if (DSKhoaHoc.containsKey(maKhoaHoc)) {
            DSKhoaHoc.put(maKhoaHoc, khoaHocMoi);
            System.out.println("Đã cập nhật khóa học: " + maKhoaHoc);
        } else {
            System.out.println("Không tìm thấy khóa học để cập nhật: " + maKhoaHoc);
        }
    }
    
    // Cập nhật từng thuộc tính
    public void capNhatTenKhoaHoc(String maKhoaHoc, String tenKhoaHocMoi) {
        KhoaHoc kh = DSKhoaHoc.get(maKhoaHoc);
        if (kh != null) {
            kh.setTenKhoaHoc(tenKhoaHocMoi);
            System.out.println("Đã cập nhật tên khóa học: " + maKhoaHoc);
        } else {
            System.out.println("Không tìm thấy khóa học: " + maKhoaHoc);
        }
    }
    
    public void capNhatMoTa(String maKhoaHoc, String moTaMoi) {
        KhoaHoc kh = DSKhoaHoc.get(maKhoaHoc);
        if (kh != null) {
            kh.setMoTa(moTaMoi);
            System.out.println("Đã cập nhật mô tả khóa học: " + maKhoaHoc);
        } else {
            System.out.println("Không tìm thấy khóa học: " + maKhoaHoc);
        }
    }
    
    // Kiểm tra tồn tại
    public boolean tonTai(String maKhoaHoc) {
        return DSKhoaHoc.containsKey(maKhoaHoc);
    }
    
    // Đếm số lượng
    public int demSoLuong() {
        return DSKhoaHoc.size();
    }
    
    // Tìm khóa học theo môn học
    public void timKhoaHocTheoMon(String monHoc) {
        System.out.println("\n=== KHÓA HỌC MÔN: " + monHoc + " ===");
        boolean found = false;
        for (KhoaHoc kh : DSKhoaHoc.values()) {
            if (kh.getMonHoc().equals(monHoc)) {
                System.out.println(kh);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không có khóa học nào cho môn: " + monHoc);
        }
    }
    
    // Getter
    public HashMap<String, KhoaHoc> getDSKhoaHoc() {
        return DSKhoaHoc;
    }
}

