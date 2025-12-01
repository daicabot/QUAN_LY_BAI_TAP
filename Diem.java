import java.time.LocalDateTime;

// Class Diem - Implement IChamDiem
public class Diem implements IChamDiem {
    private String maDiem;
    private String maBaiNop;
    private double diem;
    private double diemToiDa;
    private String nhanXet;
    private String nguoiCham;
    private LocalDateTime thoiGianCham;
    
    // Constructor
    public Diem(String maDiem, String maBaiNop, double diemToiDa, String nguoiCham) {
        this.maDiem = maDiem;
        this.maBaiNop = maBaiNop;
        this.diemToiDa = diemToiDa;
        this.nguoiCham = nguoiCham;
        this.diem = 0.0;
        this.nhanXet = "";
        this.thoiGianCham = null;
    }
    
    // Getter và Setter
    public String getMaDiem() {
        return maDiem;
    }
    
    public void setMaDiem(String maDiem) {
        this.maDiem = maDiem;
    }
    
    public String getMaBaiNop() {
        return maBaiNop;
    }
    
    public void setMaBaiNop(String maBaiNop) {
        this.maBaiNop = maBaiNop;
    }
    
    public double getDiem() {
        return diem;
    }
    
    public void setDiem(double diem) {
        this.diem = diem;
    }
    
    public double getDiemToiDa() {
        return diemToiDa;
    }
    
    public void setDiemToiDa(double diemToiDa) {
        this.diemToiDa = diemToiDa;
    }
    
    public String getNhanXet() {
        return nhanXet;
    }
    
    public void setNhanXet(String nhanXet) {
        this.nhanXet = nhanXet;
    }
    
    public String getNguoiCham() {
        return nguoiCham;
    }
    
    public void setNguoiCham(String nguoiCham) {
        this.nguoiCham = nguoiCham;
    }
    
    public LocalDateTime getThoiGianCham() {
        return thoiGianCham;
    }
    
    public void setThoiGianCham(LocalDateTime thoiGianCham) {
        this.thoiGianCham = thoiGianCham;
    }
    
    // Implement IChamDiem
    @Override
    public void chamDiem(double diem, String nhanxet) {
        if (diem >= 0 && diem <= diemToiDa) {
            this.diem = diem;
            this.nhanXet = nhanxet;
            this.thoiGianCham = LocalDateTime.now();
            System.out.println("Đã chấm điểm: " + diem + "/" + diemToiDa);
        } else {
            System.out.println("Điểm không hợp lệ!");
        }
    }
    
    @Override
    public double tinhDiem() {
        return (diem / diemToiDa) * 100;
    }
    
    @Override
    public String toString() {
        return "Diem{" +
                "maDiem='" + maDiem + '\'' +
                ", maBaiNop='" + maBaiNop + '\'' +
                ", diem=" + diem +
                ", diemToiDa=" + diemToiDa +
                ", nhanXet='" + nhanXet + '\'' +
                ", nguoiCham='" + nguoiCham + '\'' +
                '}';
    }
}

