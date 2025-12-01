// Class BaiTap - Kế thừa từ BaiTapTruuTuong
public class BaiTap extends BaiTapTruuTuong {
    private String loaiBaiTap;
    
    // Constructor
    public BaiTap(String maBaiTap, String maKhoaHoc, String maNguoiDung, 
                  String tieuDe, String moTa, double diemToiDa, String hanNop, 
                  String ngayTao, String loaiBaiTap) {
        super(maBaiTap, maKhoaHoc, maNguoiDung, tieuDe, moTa, diemToiDa, hanNop, ngayTao);
        this.loaiBaiTap = loaiBaiTap;
    }
    
    // Getter và Setter
    public String getLoaiBaiTap() {
        return loaiBaiTap;
    }
    
    public void setLoaiBaiTap(String loaiBaiTap) {
        this.loaiBaiTap = loaiBaiTap;
    }
    
    // Implement abstract method
    @Override
    public String layLoaiBaiTap() {
        return loaiBaiTap;
    }
    
    @Override
    public String toString() {
        return "BaiTap{" +
                "maBaiTap='" + maBaiTap + '\'' +
                ", tieuDe='" + tieuDe + '\'' +
                ", loaiBaiTap='" + loaiBaiTap + '\'' +
                ", diemToiDa=" + diemToiDa +
                ", hanNop='" + hanNop + '\'' +
                '}';
    }
}

