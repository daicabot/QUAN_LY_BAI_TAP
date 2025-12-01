// Abstract class NguoiDung - Lớp trừu tượng cho người dùng
public abstract class NguoiDung {
    protected String maNguoiDung;
    protected String ho;
    protected String ten;
    protected String email;
    protected String chucVu;
    
    // Constructor
    public NguoiDung(String maNguoiDung, String ho, String ten, String email, String chucVu) {
        this.maNguoiDung = maNguoiDung;
        this.ho = ho;
        this.ten = ten;
        this.email = email;
        this.chucVu = chucVu;
    }
    
    // Getter và Setter
    public String getMaNguoiDung() {
        return maNguoiDung;
    }
    
    public void setMaNguoiDung(String maNguoiDung) {
        this.maNguoiDung = maNguoiDung;
    }
    
    public String getHo() {
        return ho;
    }
    
    public void setHo(String ho) {
        this.ho = ho;
    }
    
    public String getTen() {
        return ten;
    }
    
    public void setTen(String ten) {
        this.ten = ten;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getChucVu() {
        return chucVu;
    }
    
    public void setChucVu(String chucVu) {
        this.chucVu = chucVu;
    }
    
    @Override
    public String toString() {
        return "NguoiDung{" +
                "maNguoiDung='" + maNguoiDung + '\'' +
                ", ho='" + ho + '\'' +
                ", ten='" + ten + '\'' +
                ", email='" + email + '\'' +
                ", chucVu='" + chucVu + '\'' +
                '}';
    }
}

