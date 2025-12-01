import java.util.HashMap;

// Class QuanLyBaiNop - Quản lý danh sách bài nộp
public class QuanLyBaiNop {
    private HashMap<String, BaiNop> DSBaiNop;
    
    // Constructor
    public QuanLyBaiNop() {
        this.DSBaiNop = new HashMap<>();
    }
    
    // Thêm bài nộp
    public void themBaiNop(BaiNop baiNop) {
        if (baiNop != null && baiNop.getMaBaiNop() != null) {
            DSBaiNop.put(baiNop.getMaBaiNop(), baiNop);
            System.out.println("Đã thêm bài nộp: " + baiNop.getMaBaiNop());
        }
    }
    
    // Hiển thị danh sách bài nộp
    public void hienThiBaiNop() {
        System.out.println("\n=== DANH SÁCH BÀI NỘP ===");
        if (DSBaiNop.isEmpty()) {
            System.out.println("Danh sách trống!");
        } else {
            for (BaiNop bn : DSBaiNop.values()) {
                System.out.println(bn);
            }
        }
    }
    
    // Xóa bài nộp
    public void xoaBaiNop(String maBaiNop) {
        if (DSBaiNop.remove(maBaiNop) != null) {
            System.out.println("Đã xóa bài nộp: " + maBaiNop);
        } else {
            System.out.println("Không tìm thấy bài nộp: " + maBaiNop);
        }
    }
    
    // Tìm bài nộp
    public BaiNop timBaiNop(String maBaiNop) {
        BaiNop baiNop = DSBaiNop.get(maBaiNop);
        if (baiNop != null) {
            System.out.println("Tìm thấy: " + baiNop);
        } else {
            System.out.println("Không tìm thấy bài nộp: " + maBaiNop);
        }
        return baiNop;
    }
    
    // Cập nhật bài nộp (thay thế toàn bộ)
    public void capNhatBaiNop(String maBaiNop, BaiNop baiNopMoi) {
        if (DSBaiNop.containsKey(maBaiNop)) {
            DSBaiNop.put(maBaiNop, baiNopMoi);
            System.out.println("Đã cập nhật bài nộp: " + maBaiNop);
        } else {
            System.out.println("Không tìm thấy bài nộp để cập nhật: " + maBaiNop);
        }
    }
    
    // Cập nhật từng thuộc tính
    public void capNhatNoiDung(String maBaiNop, String noiDungMoi) {
        BaiNop bn = DSBaiNop.get(maBaiNop);
        if (bn != null) {
            bn.setNoiDung(noiDungMoi);
            System.out.println("Đã cập nhật nội dung bài nộp: " + maBaiNop);
        } else {
            System.out.println("Không tìm thấy bài nộp: " + maBaiNop);
        }
    }
    
    public void capNhatTrangThai(String maBaiNop, String trangThaiMoi) {
        BaiNop bn = DSBaiNop.get(maBaiNop);
        if (bn != null) {
            bn.setTrangThai(trangThaiMoi);
            System.out.println("Đã cập nhật trạng thái bài nộp: " + maBaiNop);
        } else {
            System.out.println("Không tìm thấy bài nộp: " + maBaiNop);
        }
    }
    
    // Kiểm tra tồn tại
    public boolean tonTai(String maBaiNop) {
        return DSBaiNop.containsKey(maBaiNop);
    }
    
    // Đếm số lượng
    public int demSoLuong() {
        return DSBaiNop.size();
    }
    
    // Tìm bài nộp theo mã bài tập
    public void timBaiNopTheoBaiTap(String maBaiTap) {
        System.out.println("\n=== BÀI NỘP CỦA BÀI TẬP: " + maBaiTap + " ===");
        boolean found = false;
        for (BaiNop bn : DSBaiNop.values()) {
            if (bn.getMaBaiTap().equals(maBaiTap)) {
                System.out.println(bn);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không có bài nộp nào cho bài tập: " + maBaiTap);
        }
    }
    
    // Getter
    public HashMap<String, BaiNop> getDSBaiNop() {
        return DSBaiNop;
    }
}

