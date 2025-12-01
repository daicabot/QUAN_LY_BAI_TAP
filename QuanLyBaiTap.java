import java.util.HashMap;

// Class QuanLyBaiTap - Quản lý danh sách bài tập
public class QuanLyBaiTap {
    private HashMap<String, BaiTap> DSBaiTap;
    
    // Constructor
    public QuanLyBaiTap() {
        this.DSBaiTap = new HashMap<>();
    }
    
    // Thêm bài tập
    public void themBaiTap(BaiTap baiTap) {
        if (baiTap != null && baiTap.getMaBaiTap() != null) {
            DSBaiTap.put(baiTap.getMaBaiTap(), baiTap);
            System.out.println("Đã thêm bài tập: " + baiTap.getTieuDe());
        }
    }
    
    // Hiển thị danh sách bài tập
    public void hienThiBaiTap() {
        System.out.println("\n=== DANH SÁCH BÀI TẬP ===");
        if (DSBaiTap.isEmpty()) {
            System.out.println("Danh sách trống!");
        } else {
            for (BaiTap bt : DSBaiTap.values()) {
                System.out.println(bt);
            }
        }
    }
    
    // Xóa bài tập
    public void xoaBaiTap(String maBaiTap) {
        if (DSBaiTap.remove(maBaiTap) != null) {
            System.out.println("Đã xóa bài tập: " + maBaiTap);
        } else {
            System.out.println("Không tìm thấy bài tập: " + maBaiTap);
        }
    }
    
    // Tìm bài tập
    public BaiTap timBaiTap(String maBaiTap) {
        BaiTap baiTap = DSBaiTap.get(maBaiTap);
        if (baiTap != null) {
            System.out.println("Tìm thấy: " + baiTap);
        } else {
            System.out.println("Không tìm thấy bài tập: " + maBaiTap);
        }
        return baiTap;
    }
    
    // Cập nhật bài tập 
    public void capNhatBaiTap(String maBaiTap, BaiTap baiTapMoi) {
        if (DSBaiTap.containsKey(maBaiTap)) {
            DSBaiTap.put(maBaiTap, baiTapMoi);
            System.out.println("Đã cập nhật bài tập: " + maBaiTap);
        } else {
            System.out.println("Không tìm thấy bài tập để cập nhật: " + maBaiTap);
        }
    }
    
    // Cập nhật từng thuộc tính
    public void capNhatTieuDe(String maBaiTap, String tieuDeMoi) {
        BaiTap bt = DSBaiTap.get(maBaiTap);
        if (bt != null) {
            bt.setTieuDe(tieuDeMoi);
            System.out.println("Đã cập nhật tiêu đề bài tập: " + maBaiTap);
        } else {
            System.out.println("Không tìm thấy bài tập: " + maBaiTap);
        }
    }
    
    public void capNhatMoTa(String maBaiTap, String moTaMoi) {
        BaiTap bt = DSBaiTap.get(maBaiTap);
        if (bt != null) {
            bt.setMoTa(moTaMoi);
            System.out.println("Đã cập nhật mô tả bài tập: " + maBaiTap);
        } else {
            System.out.println("Không tìm thấy bài tập: " + maBaiTap);
        }
    }
    
    public void capNhatDiemToiDa(String maBaiTap, double diemToiDaMoi) {
        BaiTap bt = DSBaiTap.get(maBaiTap);
        if (bt != null) {
            bt.setDiemToiDa(diemToiDaMoi);
            System.out.println("Đã cập nhật điểm tối đa bài tập: " + maBaiTap);
        } else {
            System.out.println("Không tìm thấy bài tập: " + maBaiTap);
        }
    }
    
    // Kiểm tra tồn tại
    public boolean tonTai(String maBaiTap) {
        return DSBaiTap.containsKey(maBaiTap);
    }
    
    // Đếm số lượng
    public int demSoLuong() {
        return DSBaiTap.size();
    }
    
    // Getter
    public HashMap<String, BaiTap> getDSBaiTap() {
        return DSBaiTap;
    }
}

