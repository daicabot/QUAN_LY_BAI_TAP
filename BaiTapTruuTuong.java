// Abstract class BaiTapTruuTuong - Lớp trừu tượng cho bài tập
// Implement IChamDiem và INopBai
public abstract class BaiTapTruuTuong implements IChamDiem, INopBai {
    protected String maBaiTap;
    protected String maKhoaHoc;
    protected String maNguoiDung;
    protected String tieuDe;
    protected String moTa;
    protected double diemToiDa;
    protected String hanNop;
    protected String ngayTao;
    
    // Constructor
    public BaiTapTruuTuong(String maBaiTap, String maKhoaHoc, String maNguoiDung, 
                           String tieuDe, String moTa, double diemToiDa, String hanNop, String ngayTao) {
        this.maBaiTap = maBaiTap;
        this.maKhoaHoc = maKhoaHoc;
        this.maNguoiDung = maNguoiDung;
        this.tieuDe = tieuDe;
        this.moTa = moTa;
        this.diemToiDa = diemToiDa;
        this.hanNop = hanNop;
        this.ngayTao = ngayTao;
    }
    
    // Getter và Setter
    public String getMaBaiTap() {
        return maBaiTap;
    }
    
    public void setMaBaiTap(String maBaiTap) {
        this.maBaiTap = maBaiTap;
    }
    
    public String getMaKhoaHoc() {
        return maKhoaHoc;
    }
    
    public void setMaKhoaHoc(String maKhoaHoc) {
        this.maKhoaHoc = maKhoaHoc;
    }
    
    public String getMaNguoiDung() {
        return maNguoiDung;
    }
    
    public void setMaNguoiDung(String maNguoiDung) {
        this.maNguoiDung = maNguoiDung;
    }
    
    public String getTieuDe() {
        return tieuDe;
    }
    
    public void setTieuDe(String tieuDe) {
        this.tieuDe = tieuDe;
    }
    
    public String getMoTa() {
        return moTa;
    }
    
    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }
    
    public double getDiemToiDa() {
        return diemToiDa;
    }
    
    public void setDiemToiDa(double diemToiDa) {
        this.diemToiDa = diemToiDa;
    }
    
    public String getHanNop() {
        return hanNop;
    }
    
    public void setHanNop(String hanNop) {
        this.hanNop = hanNop;
    }
    
    public String getNgayTao() {
        return ngayTao;
    }
    
    public void setNgayTao(String ngayTao) {
        this.ngayTao = ngayTao;
    }
    
    // Abstract method - phải implement ở lớp con
    public abstract String layLoaiBaiTap();
    
    // Implement IChamDiem
    @Override
    public void chamDiem(double diem, String nhanxet) {
        System.out.println("Chấm điểm cho bài tập: " + diem + "/" + diemToiDa);
        System.out.println("Nhận xét: " + nhanxet);
    }
    
    @Override
    public double tinhDiem() {
        return diemToiDa;
    }
    
    // Implement INopBai
    @Override
    public void nopBai() {
        System.out.println("Nộp bài tập: " + tieuDe);
    }
    
    @Override
    public boolean kiemTraHopLe() {
        return tieuDe != null && !tieuDe.isEmpty() && diemToiDa > 0;
    }
}

