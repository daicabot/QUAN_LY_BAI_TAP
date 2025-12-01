import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Class BaiNop - Implement INopBai
public class BaiNop implements INopBai {
    private String maBaiNop;
    private String maBaiTap;
    private String maHocSinh;
    private String noiDung;
    private String thoiGianNop;
    private String trangThai;
    private LocalDateTime ngayTao;
    
    // Constructor
    public BaiNop(String maBaiNop, String maBaiTap, String maHocSinh, 
                  String noiDung, String thoiGianNop, String trangThai) {
        this.maBaiNop = maBaiNop;
        this.maBaiTap = maBaiTap;
        this.maHocSinh = maHocSinh;
        this.noiDung = noiDung;
        this.thoiGianNop = thoiGianNop;
        this.trangThai = trangThai;
        this.ngayTao = LocalDateTime.now();
    }
    
    // Getter và Setter
    public String getMaBaiNop() {
        return maBaiNop;
    }
    
    public void setMaBaiNop(String maBaiNop) {
        this.maBaiNop = maBaiNop;
    }
    
    public String getMaBaiTap() {
        return maBaiTap;
    }
    
    public void setMaBaiTap(String maBaiTap) {
        this.maBaiTap = maBaiTap;
    }
    
    public String getMaHocSinh() {
        return maHocSinh;
    }
    
    public void setMaHocSinh(String maHocSinh) {
        this.maHocSinh = maHocSinh;
    }
    
    public String getNoiDung() {
        return noiDung;
    }
    
    public void setNoiDung(String noiDung) {
        this.noiDung = noiDung;
    }
    
    public String getThoiGianNop() {
        return thoiGianNop;
    }
    
    public void setThoiGianNop(String thoiGianNop) {
        this.thoiGianNop = thoiGianNop;
    }
    
    public String getTrangThai() {
        return trangThai;
    }
    
    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }
    
    public LocalDateTime getNgayTao() {
        return ngayTao;
    }
    
    public void setNgayTao(LocalDateTime ngayTao) {
        this.ngayTao = ngayTao;
    }
    
    // Implement INopBai
    @Override
    public void nopBai() {
        this.trangThai = "Đã nộp";
        this.thoiGianNop = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println("Đã nộp bài: " + maBaiNop);
    }
    
    @Override
    public boolean kiemTraHopLe() {
        return noiDung != null && !noiDung.isEmpty() && maBaiTap != null;
    }
    
    @Override
    public String toString() {
        return "BaiNop{" +
                "maBaiNop='" + maBaiNop + '\'' +
                ", maBaiTap='" + maBaiTap + '\'' +
                ", maHocSinh='" + maHocSinh + '\'' +
                ", trangThai='" + trangThai + '\'' +
                ", thoiGianNop='" + thoiGianNop + '\'' +
                '}';
    }
}

