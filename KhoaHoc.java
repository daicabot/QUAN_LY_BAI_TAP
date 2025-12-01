// Class KhoaHoc
public class KhoaHoc {
    private String maKhoaHoc;
    private String tenKhoaHoc;
    private String monHoc;
    private String moTa;
    
    // Constructor
    public KhoaHoc(String maKhoaHoc, String tenKhoaHoc, String monHoc, String moTa) {
        this.maKhoaHoc = maKhoaHoc;
        this.tenKhoaHoc = tenKhoaHoc;
        this.monHoc = monHoc;
        this.moTa = moTa;
    }
    
    // Getter và Setter
    public String getMaKhoaHoc() {
        return maKhoaHoc;
    }
    
    public void setMaKhoaHoc(String maKhoaHoc) {
        this.maKhoaHoc = maKhoaHoc;
    }
    
    public String getTenKhoaHoc() {
        return tenKhoaHoc;
    }
    
    public void setTenKhoaHoc(String tenKhoaHoc) {
        this.tenKhoaHoc = tenKhoaHoc;
    }
    
    public String getMonHoc() {
        return monHoc;
    }
    
    public void setMonHoc(String monHoc) {
        this.monHoc = monHoc;
    }
    
    public String getMoTa() {
        return moTa;
    }
    
    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }
    
    @Override
    public String toString() {
        return "KhoaHoc{" +
                "maKhoaHoc='" + maKhoaHoc + '\'' +
                ", tenKhoaHoc='" + tenKhoaHoc + '\'' +
                ", monHoc='" + monHoc + '\'' +
                ", moTa='" + moTa + '\'' +
                '}';
    }
}

