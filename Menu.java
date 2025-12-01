import java.util.Scanner;

// Class Menu - Menu tương tác với người dùng
public class Menu {
    private Scanner scanner;
    private QuanLyGiaoVien qlGiaoVien;
    private QuanLyHocSinh qlHocSinh;
    private QuanLyKhoaHoc qlKhoaHoc;
    private QuanLyBaiTap qlBaiTap;
    private QuanLyBaiNop qlBaiNop;
    private QuanLyDiem qlDiem;
    
    // Constructor
    public Menu() {
        this.scanner = new Scanner(System.in);
        this.qlGiaoVien = new QuanLyGiaoVien();
        this.qlHocSinh = new QuanLyHocSinh();
        this.qlKhoaHoc = new QuanLyKhoaHoc();
        this.qlBaiTap = new QuanLyBaiTap();
        this.qlBaiNop = new QuanLyBaiNop();
        this.qlDiem = new QuanLyDiem();
    }
    
    // Hiển thị menu chính
    public void hienThiMenuChinh() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║   HỆ THỐNG QUẢN LÝ BÀI TẬP           ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  1. Quản lý Giáo viên                ║");
        System.out.println("║  2. Quản lý Học sinh                 ║");
        System.out.println("║  3. Quản lý Khóa học                 ║");
        System.out.println("║  4. Quản lý Bài tập                  ║");
        System.out.println("║  5. Quản lý Bài nộp                  ║");
        System.out.println("║  6. Quản lý Điểm                     ║");
        System.out.println("║  0. Thoát                            ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.print("Chọn chức năng: ");
    }
    
    // Menu quản lý Giáo viên
    public void menuQuanLyGiaoVien() {
        int luaChon;
        do {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║   QUẢN LÝ GIÁO VIÊN                  ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Thêm giáo viên                   ║");
            System.out.println("║  2. Hiển thị danh sách               ║");
            System.out.println("║  3. Tìm giáo viên                    ║");
            System.out.println("║  4. Cập nhật giáo viên               ║");
            System.out.println("║  5. Xóa giáo viên                    ║");
            System.out.println("║  0. Quay lại                         ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Chọn: ");
            luaChon = scanner.nextInt();
            scanner.nextLine(); // Đọc ký tự xuống dòng
            
            switch (luaChon) {
                case 1:
                    themGiaoVien();
                    break;
                case 2:
                    qlGiaoVien.hienThiGiaoVien();
                    break;
                case 3:
                    timGiaoVien();
                    break;
                case 4:
                    capNhatGiaoVien();
                    break;
                case 5:
                    xoaGiaoVien();
                    break;
                case 0:
                    System.out.println("Quay lại menu chính...");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (luaChon != 0);
    }
    
    // Thêm giáo viên
    private void themGiaoVien() {
        System.out.println("\n--- THÊM GIÁO VIÊN MỚI ---");
        System.out.print("Mã giáo viên: ");
        String maGV = scanner.nextLine();
        System.out.print("Họ: ");
        String ho = scanner.nextLine();
        System.out.print("Tên: ");
        String ten = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Chức vụ: ");
        String chucVu = scanner.nextLine();
        System.out.print("Môn giảng dạy: ");
        String monGiangDay = scanner.nextLine();
        
        GiaoVien gv = new GiaoVien(maGV, ho, ten, email, chucVu, monGiangDay);
        qlGiaoVien.themGiaoVien(gv);
    }
    
    // Tìm giáo viên
    private void timGiaoVien() {
        System.out.print("\nNhập mã giáo viên cần tìm: ");
        String maGV = scanner.nextLine();
        qlGiaoVien.timGiaoVien(maGV);
    }
    
    // Cập nhật giáo viên
    private void capNhatGiaoVien() {
        System.out.print("\nNhập mã giáo viên cần cập nhật: ");
        String maGV = scanner.nextLine();
        
        if (qlGiaoVien.tonTai(maGV)) {
            System.out.println("1. Cập nhật tên");
            System.out.println("2. Cập nhật môn giảng dạy");
            System.out.println("3. Cập nhật toàn bộ");
            System.out.print("Chọn: ");
            int chon = scanner.nextInt();
            scanner.nextLine();
            
            if (chon == 1) {
                System.out.print("Họ mới: ");
                String ho = scanner.nextLine();
                System.out.print("Tên mới: ");
                String ten = scanner.nextLine();
                qlGiaoVien.capNhatTen(maGV, ho, ten);
            } else if (chon == 2) {
                System.out.print("Môn giảng dạy mới: ");
                String mon = scanner.nextLine();
                qlGiaoVien.capNhatMonGiangDay(maGV, mon);
            } else if (chon == 3) {
                System.out.print("Họ: ");
                String ho = scanner.nextLine();
                System.out.print("Tên: ");
                String ten = scanner.nextLine();
                System.out.print("Email: ");
                String email = scanner.nextLine();
                System.out.print("Chức vụ: ");
                String chucVu = scanner.nextLine();
                System.out.print("Môn giảng dạy: ");
                String monGiangDay = scanner.nextLine();
                GiaoVien gvMoi = new GiaoVien(maGV, ho, ten, email, chucVu, monGiangDay);
                qlGiaoVien.capNhatGiaoVien(maGV, gvMoi);
            }
        } else {
            System.out.println("Không tìm thấy giáo viên!");
        }
    }
    
    // Xóa giáo viên
    private void xoaGiaoVien() {
        System.out.print("\nNhập mã giáo viên cần xóa: ");
        String maGV = scanner.nextLine();
        qlGiaoVien.xoaGiaoVien(maGV);
    }
    
    // Menu quản lý Học sinh
    public void menuQuanLyHocSinh() {
        int luaChon;
        do {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║   QUẢN LÝ HỌC SINH                   ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Thêm học sinh                    ║");
            System.out.println("║  2. Hiển thị danh sách               ║");
            System.out.println("║  3. Tìm học sinh                     ║");
            System.out.println("║  4. Cập nhật học sinh                ║");
            System.out.println("║  5. Xóa học sinh                     ║");
            System.out.println("║  6. Tìm học sinh theo lớp            ║");
            System.out.println("║  0. Quay lại                         ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Chọn: ");
            luaChon = scanner.nextInt();
            scanner.nextLine();
            
            switch (luaChon) {
                case 1:
                    themHocSinh();
                    break;
                case 2:
                    qlHocSinh.hienThiHocSinh();
                    break;
                case 3:
                    timHocSinh();
                    break;
                case 4:
                    capNhatHocSinh();
                    break;
                case 5:
                    xoaHocSinh();
                    break;
                case 6:
                    timHocSinhTheoLop();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (luaChon != 0);
    }
    
    // Thêm học sinh
    private void themHocSinh() {
        System.out.println("\n--- THÊM HỌC SINH MỚI ---");
        System.out.print("Mã học sinh: ");
        String maHS = scanner.nextLine();
        System.out.print("Họ: ");
        String ho = scanner.nextLine();
        System.out.print("Tên: ");
        String ten = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Chức vụ: ");
        String chucVu = scanner.nextLine();
        System.out.print("Lớp: ");
        String lop = scanner.nextLine();
        System.out.print("Mã lớp: ");
        String maLop = scanner.nextLine();
        
        HocSinh hs = new HocSinh(maHS, ho, ten, email, chucVu, lop, maLop);
        qlHocSinh.themHocSinh(hs);
    }
    
    // Tìm học sinh
    private void timHocSinh() {
        System.out.print("\nNhập mã học sinh cần tìm: ");
        String maHS = scanner.nextLine();
        qlHocSinh.timHocSinh(maHS);
    }
    
    // Cập nhật học sinh
    private void capNhatHocSinh() {
        System.out.print("\nNhập mã học sinh cần cập nhật: ");
        String maHS = scanner.nextLine();
        
        if (qlHocSinh.tonTai(maHS)) {
            System.out.println("1. Cập nhật tên");
            System.out.println("2. Cập nhật lớp");
            System.out.println("3. Cập nhật toàn bộ");
            System.out.print("Chọn: ");
            int chon = scanner.nextInt();
            scanner.nextLine();
            
            if (chon == 1) {
                System.out.print("Họ mới: ");
                String ho = scanner.nextLine();
                System.out.print("Tên mới: ");
                String ten = scanner.nextLine();
                qlHocSinh.capNhatTen(maHS, ho, ten);
            } else if (chon == 2) {
                System.out.print("Lớp mới: ");
                String lop = scanner.nextLine();
                System.out.print("Mã lớp mới: ");
                String maLop = scanner.nextLine();
                qlHocSinh.capNhatLop(maHS, lop, maLop);
            } else if (chon == 3) {
                System.out.print("Họ: ");
                String ho = scanner.nextLine();
                System.out.print("Tên: ");
                String ten = scanner.nextLine();
                System.out.print("Email: ");
                String email = scanner.nextLine();
                System.out.print("Chức vụ: ");
                String chucVu = scanner.nextLine();
                System.out.print("Lớp: ");
                String lop = scanner.nextLine();
                System.out.print("Mã lớp: ");
                String maLop = scanner.nextLine();
                HocSinh hsMoi = new HocSinh(maHS, ho, ten, email, chucVu, lop, maLop);
                qlHocSinh.capNhatHocSinh(maHS, hsMoi);
            }
        } else {
            System.out.println("Không tìm thấy học sinh!");
        }
    }
    
    // Xóa học sinh
    private void xoaHocSinh() {
        System.out.print("\nNhập mã học sinh cần xóa: ");
        String maHS = scanner.nextLine();
        qlHocSinh.xoaHocSinh(maHS);
    }
    
    // Tìm học sinh theo lớp
    private void timHocSinhTheoLop() {
        System.out.print("\nNhập mã lớp cần tìm: ");
        String maLop = scanner.nextLine();
        qlHocSinh.timHocSinhTheoLop(maLop);
    }
    
    // Menu quản lý Khóa học
    public void menuQuanLyKhoaHoc() {
        int luaChon;
        do {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║   QUẢN LÝ KHÓA HỌC                   ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Thêm khóa học                    ║");
            System.out.println("║  2. Hiển thị danh sách               ║");
            System.out.println("║  3. Tìm khóa học                     ║");
            System.out.println("║  4. Cập nhật khóa học                ║");
            System.out.println("║  5. Xóa khóa học                     ║");
            System.out.println("║  6. Tìm khóa học theo môn            ║");
            System.out.println("║  0. Quay lại                         ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Chọn: ");
            luaChon = scanner.nextInt();
            scanner.nextLine();
            
            switch (luaChon) {
                case 1:
                    themKhoaHoc();
                    break;
                case 2:
                    qlKhoaHoc.hienThiKhoaHoc();
                    break;
                case 3:
                    timKhoaHoc();
                    break;
                case 4:
                    capNhatKhoaHoc();
                    break;
                case 5:
                    xoaKhoaHoc();
                    break;
                case 6:
                    timKhoaHocTheoMon();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (luaChon != 0);
    }
    
    // Thêm khóa học
    private void themKhoaHoc() {
        System.out.println("\n--- THÊM KHÓA HỌC MỚI ---");
        System.out.print("Mã khóa học: ");
        String maKH = scanner.nextLine();
        System.out.print("Tên khóa học: ");
        String tenKH = scanner.nextLine();
        System.out.print("Môn học: ");
        String monHoc = scanner.nextLine();
        System.out.print("Mô tả: ");
        String moTa = scanner.nextLine();
        
        KhoaHoc kh = new KhoaHoc(maKH, tenKH, monHoc, moTa);
        qlKhoaHoc.themKhoaHoc(kh);
    }
    
    // Tìm khóa học
    private void timKhoaHoc() {
        System.out.print("\nNhập mã khóa học cần tìm: ");
        String maKH = scanner.nextLine();
        qlKhoaHoc.timKhoaHoc(maKH);
    }
    
    // Cập nhật khóa học
    private void capNhatKhoaHoc() {
        System.out.print("\nNhập mã khóa học cần cập nhật: ");
        String maKH = scanner.nextLine();
        
        if (qlKhoaHoc.tonTai(maKH)) {
            System.out.println("1. Cập nhật tên khóa học");
            System.out.println("2. Cập nhật mô tả");
            System.out.println("3. Cập nhật toàn bộ");
            System.out.print("Chọn: ");
            int chon = scanner.nextInt();
            scanner.nextLine();
            
            if (chon == 1) {
                System.out.print("Tên khóa học mới: ");
                String tenKH = scanner.nextLine();
                qlKhoaHoc.capNhatTenKhoaHoc(maKH, tenKH);
            } else if (chon == 2) {
                System.out.print("Mô tả mới: ");
                String moTa = scanner.nextLine();
                qlKhoaHoc.capNhatMoTa(maKH, moTa);
            } else if (chon == 3) {
                System.out.print("Tên khóa học: ");
                String tenKH = scanner.nextLine();
                System.out.print("Môn học: ");
                String monHoc = scanner.nextLine();
                System.out.print("Mô tả: ");
                String moTa = scanner.nextLine();
                KhoaHoc khMoi = new KhoaHoc(maKH, tenKH, monHoc, moTa);
                qlKhoaHoc.capNhatKhoaHoc(maKH, khMoi);
            }
        } else {
            System.out.println("Không tìm thấy khóa học!");
        }
    }
    
    // Xóa khóa học
    private void xoaKhoaHoc() {
        System.out.print("\nNhập mã khóa học cần xóa: ");
        String maKH = scanner.nextLine();
        qlKhoaHoc.xoaKhoaHoc(maKH);
    }
    
    // Tìm khóa học theo môn
    private void timKhoaHocTheoMon() {
        System.out.print("\nNhập môn học cần tìm: ");
        String monHoc = scanner.nextLine();
        qlKhoaHoc.timKhoaHocTheoMon(monHoc);
    }
    
    // Menu quản lý Bài tập
    public void menuQuanLyBaiTap() {
        int luaChon;
        do {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║   QUẢN LÝ BÀI TẬP                    ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Thêm bài tập                    ║");
            System.out.println("║  2. Hiển thị danh sách              ║");
            System.out.println("║  3. Tìm bài tập                     ║");
            System.out.println("║  4. Cập nhật bài tập                ║");
            System.out.println("║  5. Xóa bài tập                     ║");
            System.out.println("║  0. Quay lại                         ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Chọn: ");
            luaChon = scanner.nextInt();
            scanner.nextLine();
            
            switch (luaChon) {
                case 1:
                    themBaiTap();
                    break;
                case 2:
                    qlBaiTap.hienThiBaiTap();
                    break;
                case 3:
                    timBaiTap();
                    break;
                case 4:
                    capNhatBaiTap();
                    break;
                case 5:
                    xoaBaiTap();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (luaChon != 0);
    }
    
    // Thêm bài tập
    private void themBaiTap() {
        System.out.println("\n--- THÊM BÀI TẬP MỚI ---");
        System.out.print("Mã bài tập: ");
        String maBT = scanner.nextLine();
        System.out.print("Mã khóa học: ");
        String maKH = scanner.nextLine();
        System.out.print("Mã người dùng (giáo viên): ");
        String maND = scanner.nextLine();
        System.out.print("Tiêu đề: ");
        String tieuDe = scanner.nextLine();
        System.out.print("Mô tả: ");
        String moTa = scanner.nextLine();
        System.out.print("Điểm tối đa: ");
        double diemToiDa = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Hạn nộp (yyyy-MM-dd): ");
        String hanNop = scanner.nextLine();
        System.out.print("Ngày tạo (yyyy-MM-dd): ");
        String ngayTao = scanner.nextLine();
        System.out.print("Loại bài tập: ");
        String loaiBaiTap = scanner.nextLine();
        
        BaiTap bt = new BaiTap(maBT, maKH, maND, tieuDe, moTa, diemToiDa, hanNop, ngayTao, loaiBaiTap);
        qlBaiTap.themBaiTap(bt);
    }
    
    // Tìm bài tập
    private void timBaiTap() {
        System.out.print("\nNhập mã bài tập cần tìm: ");
        String maBT = scanner.nextLine();
        qlBaiTap.timBaiTap(maBT);
    }
    
    // Cập nhật bài tập
    private void capNhatBaiTap() {
        System.out.print("\nNhập mã bài tập cần cập nhật: ");
        String maBT = scanner.nextLine();
        
        if (qlBaiTap.tonTai(maBT)) {
            System.out.println("1. Cập nhật tiêu đề");
            System.out.println("2. Cập nhật mô tả");
            System.out.println("3. Cập nhật điểm tối đa");
            System.out.println("4. Cập nhật toàn bộ");
            System.out.print("Chọn: ");
            int chon = scanner.nextInt();
            scanner.nextLine();
            
            if (chon == 1) {
                System.out.print("Tiêu đề mới: ");
                String tieuDe = scanner.nextLine();
                qlBaiTap.capNhatTieuDe(maBT, tieuDe);
            } else if (chon == 2) {
                System.out.print("Mô tả mới: ");
                String moTa = scanner.nextLine();
                qlBaiTap.capNhatMoTa(maBT, moTa);
            } else if (chon == 3) {
                System.out.print("Điểm tối đa mới: ");
                double diemToiDa = scanner.nextDouble();
                scanner.nextLine();
                qlBaiTap.capNhatDiemToiDa(maBT, diemToiDa);
            } else if (chon == 4) {
                BaiTap btCu = qlBaiTap.timBaiTap(maBT);
                if (btCu != null) {
                    System.out.print("Mã khóa học: ");
                    String maKH = scanner.nextLine();
                    System.out.print("Mã người dùng: ");
                    String maND = scanner.nextLine();
                    System.out.print("Tiêu đề: ");
                    String tieuDe = scanner.nextLine();
                    System.out.print("Mô tả: ");
                    String moTa = scanner.nextLine();
                    System.out.print("Điểm tối đa: ");
                    double diemToiDa = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Hạn nộp: ");
                    String hanNop = scanner.nextLine();
                    System.out.print("Ngày tạo: ");
                    String ngayTao = scanner.nextLine();
                    System.out.print("Loại bài tập: ");
                    String loaiBaiTap = scanner.nextLine();
                    BaiTap btMoi = new BaiTap(maBT, maKH, maND, tieuDe, moTa, diemToiDa, hanNop, ngayTao, loaiBaiTap);
                    qlBaiTap.capNhatBaiTap(maBT, btMoi);
                }
            }
        } else {
            System.out.println("Không tìm thấy bài tập!");
        }
    }
    
    // Xóa bài tập
    private void xoaBaiTap() {
        System.out.print("\nNhập mã bài tập cần xóa: ");
        String maBT = scanner.nextLine();
        qlBaiTap.xoaBaiTap(maBT);
    }
    
    // Menu quản lý Bài nộp
    public void menuQuanLyBaiNop() {
        int luaChon;
        do {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║   QUẢN LÝ BÀI NỘP                    ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Thêm bài nộp                    ║");
            System.out.println("║  2. Hiển thị danh sách              ║");
            System.out.println("║  3. Tìm bài nộp                     ║");
            System.out.println("║  4. Cập nhật bài nộp                ║");
            System.out.println("║  5. Xóa bài nộp                      ║");
            System.out.println("║  6. Tìm bài nộp theo bài tập         ║");
            System.out.println("║  0. Quay lại                         ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Chọn: ");
            luaChon = scanner.nextInt();
            scanner.nextLine();
            
            switch (luaChon) {
                case 1:
                    themBaiNop();
                    break;
                case 2:
                    qlBaiNop.hienThiBaiNop();
                    break;
                case 3:
                    timBaiNop();
                    break;
                case 4:
                    capNhatBaiNop();
                    break;
                case 5:
                    xoaBaiNop();
                    break;
                case 6:
                    timBaiNopTheoBaiTap();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (luaChon != 0);
    }
    
    // Thêm bài nộp
    private void themBaiNop() {
        System.out.println("\n--- THÊM BÀI NỘP MỚI ---");
        System.out.print("Mã bài nộp: ");
        String maBN = scanner.nextLine();
        System.out.print("Mã bài tập: ");
        String maBT = scanner.nextLine();
        System.out.print("Mã học sinh: ");
        String maHS = scanner.nextLine();
        System.out.print("Nội dung: ");
        String noiDung = scanner.nextLine();
        System.out.print("Trạng thái: ");
        String trangThai = scanner.nextLine();
        
        BaiNop bn = new BaiNop(maBN, maBT, maHS, noiDung, "", trangThai);
        bn.nopBai(); // Tự động cập nhật thời gian nộp
        qlBaiNop.themBaiNop(bn);
    }
    
    // Tìm bài nộp
    private void timBaiNop() {
        System.out.print("\nNhập mã bài nộp cần tìm: ");
        String maBN = scanner.nextLine();
        qlBaiNop.timBaiNop(maBN);
    }
    
    // Cập nhật bài nộp
    private void capNhatBaiNop() {
        System.out.print("\nNhập mã bài nộp cần cập nhật: ");
        String maBN = scanner.nextLine();
        
        if (qlBaiNop.tonTai(maBN)) {
            System.out.println("1. Cập nhật nội dung");
            System.out.println("2. Cập nhật trạng thái");
            System.out.println("3. Cập nhật toàn bộ");
            System.out.print("Chọn: ");
            int chon = scanner.nextInt();
            scanner.nextLine();
            
            if (chon == 1) {
                System.out.print("Nội dung mới: ");
                String noiDung = scanner.nextLine();
                qlBaiNop.capNhatNoiDung(maBN, noiDung);
            } else if (chon == 2) {
                System.out.print("Trạng thái mới: ");
                String trangThai = scanner.nextLine();
                qlBaiNop.capNhatTrangThai(maBN, trangThai);
            } else if (chon == 3) {
                BaiNop bnCu = qlBaiNop.timBaiNop(maBN);
                if (bnCu != null) {
                    System.out.print("Mã bài tập: ");
                    String maBT = scanner.nextLine();
                    System.out.print("Mã học sinh: ");
                    String maHS = scanner.nextLine();
                    System.out.print("Nội dung: ");
                    String noiDung = scanner.nextLine();
                    System.out.print("Trạng thái: ");
                    String trangThai = scanner.nextLine();
                    BaiNop bnMoi = new BaiNop(maBN, maBT, maHS, noiDung, "", trangThai);
                    qlBaiNop.capNhatBaiNop(maBN, bnMoi);
                }
            }
        } else {
            System.out.println("Không tìm thấy bài nộp!");
        }
    }
    
    // Xóa bài nộp
    private void xoaBaiNop() {
        System.out.print("\nNhập mã bài nộp cần xóa: ");
        String maBN = scanner.nextLine();
        qlBaiNop.xoaBaiNop(maBN);
    }
    
    // Tìm bài nộp theo bài tập
    private void timBaiNopTheoBaiTap() {
        System.out.print("\nNhập mã bài tập: ");
        String maBT = scanner.nextLine();
        qlBaiNop.timBaiNopTheoBaiTap(maBT);
    }
    
    // Menu quản lý Điểm
    public void menuQuanLyDiem() {
        int luaChon;
        do {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║   QUẢN LÝ ĐIỂM                       ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Thêm điểm                        ║");
            System.out.println("║  2. Hiển thị danh sách               ║");
            System.out.println("║  3. Tìm điểm                         ║");
            System.out.println("║  4. Chấm điểm                       ║");
            System.out.println("║  5. Cập nhật điểm                    ║");
            System.out.println("║  6. Xóa điểm                         ║");
            System.out.println("║  7. Tìm điểm theo bài nộp            ║");
            System.out.println("║  0. Quay lại                         ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Chọn: ");
            luaChon = scanner.nextInt();
            scanner.nextLine();
            
            switch (luaChon) {
                case 1:
                    themDiem();
                    break;
                case 2:
                    qlDiem.hienThiDiem();
                    break;
                case 3:
                    timDiem();
                    break;
                case 4:
                    chamDiem();
                    break;
                case 5:
                    capNhatDiem();
                    break;
                case 6:
                    xoaDiem();
                    break;
                case 7:
                    timDiemTheoBaiNop();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (luaChon != 0);
    }
    
    // Thêm điểm
    private void themDiem() {
        System.out.println("\n--- THÊM ĐIỂM MỚI ---");
        System.out.print("Mã điểm: ");
        String maDiem = scanner.nextLine();
        System.out.print("Mã bài nộp: ");
        String maBN = scanner.nextLine();
        System.out.print("Điểm tối đa: ");
        double diemToiDa = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Mã người chấm (giáo viên): ");
        String nguoiCham = scanner.nextLine();
        
        Diem d = new Diem(maDiem, maBN, diemToiDa, nguoiCham);
        qlDiem.themDiem(d);
    }
    
    // Tìm điểm
    private void timDiem() {
        System.out.print("\nNhập mã điểm cần tìm: ");
        String maDiem = scanner.nextLine();
        qlDiem.timDiem(maDiem);
    }
    
    // Chấm điểm
    private void chamDiem() {
        System.out.print("\nNhập mã điểm cần chấm: ");
        String maDiem = scanner.nextLine();
        Diem d = qlDiem.timDiem(maDiem);
        
        if (d != null) {
            System.out.print("Điểm số: ");
            double diem = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Nhận xét: ");
            String nhanXet = scanner.nextLine();
            d.chamDiem(diem, nhanXet);
        } else {
            System.out.println("Không tìm thấy điểm!");
        }
    }
    
    // Cập nhật điểm
    private void capNhatDiem() {
        System.out.print("\nNhập mã điểm cần cập nhật: ");
        String maDiem = scanner.nextLine();
        
        if (qlDiem.tonTai(maDiem)) {
            System.out.println("1. Cập nhật số điểm");
            System.out.println("2. Cập nhật nhận xét");
            System.out.println("3. Cập nhật toàn bộ");
            System.out.print("Chọn: ");
            int chon = scanner.nextInt();
            scanner.nextLine();
            
            if (chon == 1) {
                System.out.print("Điểm mới: ");
                double diem = scanner.nextDouble();
                scanner.nextLine();
                qlDiem.capNhatSoDiem(maDiem, diem);
            } else if (chon == 2) {
                System.out.print("Nhận xét mới: ");
                String nhanXet = scanner.nextLine();
                qlDiem.capNhatNhanXet(maDiem, nhanXet);
            } else if (chon == 3) {
                Diem dCu = qlDiem.timDiem(maDiem);
                if (dCu != null) {
                    System.out.print("Mã bài nộp: ");
                    String maBN = scanner.nextLine();
                    System.out.print("Điểm tối đa: ");
                    double diemToiDa = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Mã người chấm: ");
                    String nguoiCham = scanner.nextLine();
                    Diem dMoi = new Diem(maDiem, maBN, diemToiDa, nguoiCham);
                    qlDiem.capNhatDiem(maDiem, dMoi);
                }
            }
        } else {
            System.out.println("Không tìm thấy điểm!");
        }
    }
    
    // Xóa điểm
    private void xoaDiem() {
        System.out.print("\nNhập mã điểm cần xóa: ");
        String maDiem = scanner.nextLine();
        qlDiem.xoaDiem(maDiem);
    }
    
    // Tìm điểm theo bài nộp
    private void timDiemTheoBaiNop() {
        System.out.print("\nNhập mã bài nộp: ");
        String maBN = scanner.nextLine();
        qlDiem.timDiemTheoBaiNop(maBN);
    }
    
    // Chạy chương trình
    public void chay() {
        int luaChon;
        do {
            hienThiMenuChinh();
            luaChon = scanner.nextInt();
            scanner.nextLine(); // Đọc ký tự xuống dòng
            
            switch (luaChon) {
                case 1:
                    menuQuanLyGiaoVien();
                    break;
                case 2:
                    menuQuanLyHocSinh();
                    break;
                case 3:
                    menuQuanLyKhoaHoc();
                    break;
                case 4:
                    menuQuanLyBaiTap();
                    break;
                case 5:
                    menuQuanLyBaiNop();
                    break;
                case 6:
                    menuQuanLyDiem();
                    break;
                case 0:
                    System.out.println("\nCảm ơn bạn đã sử dụng hệ thống!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn lại.");
            }
        } while (luaChon != 0);
        
        scanner.close();
    }
}

