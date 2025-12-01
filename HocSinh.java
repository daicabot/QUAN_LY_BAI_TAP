// Class HocSinh - Kế thừa từ NguoiDung
public class HocSinh extends NguoiDung {
    private String lop;
    private String maLop;
    
    // Constructor
    public HocSinh(String maNguoiDung, String ho, String ten, String email, String chucVu, String lop, String maLop) {
        super(maNguoiDung, ho, ten, email, chucVu);
        this.lop = lop;
        this.maLop = maLop;
    }
    
    // Getter và Setter
    public String getLop() {
        return lop;
    }
    
    public void setLop(String lop) {
        this.lop = lop;
    }
    
    public String getMaLop() {
        return maLop;
    }
    
    public void setMaLop(String maLop) {
        this.maLop = maLop;
    }
    
    // Phương thức riêng
    public void nopBai() {
        System.out.println("Học sinh " + ho + " " + ten + " đang nộp bài...");
    }
    
    public void xemDiem() {
        System.out.println("Học sinh " + ho + " " + ten + " đang xem điểm...");
    }
    
    @Override
    public String toString() {
        return "HocSinh{" +
                "maNguoiDung='" + maNguoiDung + '\'' +
                ", ho='" + ho + '\'' +
                ", ten='" + ten + '\'' +
                ", email='" + email + '\'' +
                ", chucVu='" + chucVu + '\'' +
                ", lop='" + lop + '\'' +
                ", maLop='" + maLop + '\'' +
                '}';
    }
}

