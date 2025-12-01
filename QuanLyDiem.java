import java.util.HashMap;

// Class QuanLyDiem - Quản lý danh sách điểm
public class QuanLyDiem {
    private HashMap<String, Diem> DSDiem;
    
    // Constructor
    public QuanLyDiem() {
        this.DSDiem = new HashMap<>();
    }
    
    // Thêm điểm
    public void themDiem(Diem diem) {
        if (diem != null && diem.getMaDiem() != null) {
            DSDiem.put(diem.getMaDiem(), diem);
            System.out.println("Đã thêm điểm: " + diem.getMaDiem());
        }
    }
    
    // Hiển thị danh sách điểm
    public void hienThiDiem() {
        System.out.println("\n=== DANH SÁCH ĐIỂM ===");
        if (DSDiem.isEmpty()) {
            System.out.println("Danh sách trống!");
        } else {
            for (Diem d : DSDiem.values()) {
                System.out.println(d);
            }
        }
    }
    
    // Xóa điểm
    public void xoaDiem(String maDiem) {
        if (DSDiem.remove(maDiem) != null) {
            System.out.println("Đã xóa điểm: " + maDiem);
        } else {
            System.out.println("Không tìm thấy điểm: " + maDiem);
        }
    }
    
    // Tìm điểm
    public Diem timDiem(String maDiem) {
        Diem diem = DSDiem.get(maDiem);
        if (diem != null) {
            System.out.println("Tìm thấy: " + diem);
        } else {
            System.out.println("Không tìm thấy điểm: " + maDiem);
        }
        return diem;
    }
    
    // Cập nhật điểm (thay thế toàn bộ)
    public void capNhatDiem(String maDiem, Diem diemMoi) {
        if (DSDiem.containsKey(maDiem)) {
            DSDiem.put(maDiem, diemMoi);
            System.out.println("Đã cập nhật điểm: " + maDiem);
        } else {
            System.out.println("Không tìm thấy điểm để cập nhật: " + maDiem);
        }
    }
    
    // Cập nhật từng thuộc tính
    public void capNhatSoDiem(String maDiem, double diemMoi) {
        Diem d = DSDiem.get(maDiem);
        if (d != null) {
            if (diemMoi >= 0 && diemMoi <= d.getDiemToiDa()) {
                d.setDiem(diemMoi);
                System.out.println("Đã cập nhật số điểm: " + maDiem);
            } else {
                System.out.println("Điểm không hợp lệ! Phải từ 0 đến " + d.getDiemToiDa());
            }
        } else {
            System.out.println("Không tìm thấy điểm: " + maDiem);
        }
    }
    
    public void capNhatNhanXet(String maDiem, String nhanXetMoi) {
        Diem d = DSDiem.get(maDiem);
        if (d != null) {
            d.setNhanXet(nhanXetMoi);
            System.out.println("Đã cập nhật nhận xét: " + maDiem);
        } else {
            System.out.println("Không tìm thấy điểm: " + maDiem);
        }
    }
    
    // Kiểm tra tồn tại
    public boolean tonTai(String maDiem) {
        return DSDiem.containsKey(maDiem);
    }
    
    // Đếm số lượng
    public int demSoLuong() {
        return DSDiem.size();
    }
    
    // Tìm điểm theo mã bài nộp
    public Diem timDiemTheoBaiNop(String maBaiNop) {
        for (Diem d : DSDiem.values()) {
            if (d.getMaBaiNop().equals(maBaiNop)) {
                System.out.println("Tìm thấy điểm cho bài nộp " + maBaiNop + ": " + d);
                return d;
            }
        }
        System.out.println("Không tìm thấy điểm cho bài nộp: " + maBaiNop);
        return null;
    }
    
    // Getter
    public HashMap<String, Diem> getDSDiem() {
        return DSDiem;
    }
}

