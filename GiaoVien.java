// Class GiaoVien - Kế thừa từ NguoiDung
public class GiaoVien extends NguoiDung {
    private String monGiangDay;
    
    // Constructor
    public GiaoVien(String maNguoiDung, String ho, String ten, String email, String chucVu, String monGiangDay) {
        super(maNguoiDung, ho, ten, email, chucVu);
        this.monGiangDay = monGiangDay;
    }
    
    // Getter và Setter
    public String getMonGiangDay() {
        return monGiangDay;
    }
    
    public void setMonGiangDay(String monGiangDay) {
        this.monGiangDay = monGiangDay;
    }
    
    // Phương thức riêng
    public void taoBaiTap() {
        System.out.println("Giáo viên " + ho + " " + ten + " đang tạo bài tập...");
    }
    
    public void chamDiem() {
        System.out.println("Giáo viên " + ho + " " + ten + " đang chấm điểm...");
    }
    
    @Override
    public String toString() {
        return "GiaoVien{" +
                "maNguoiDung='" + maNguoiDung + '\'' +
                ", ho='" + ho + '\'' +
                ", ten='" + ten + '\'' +
                ", email='" + email + '\'' +
                ", chucVu='" + chucVu + '\'' +
                ", monGiangDay='" + monGiangDay + '\'' +
                '}';
    }
}

