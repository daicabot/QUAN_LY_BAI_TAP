// Class Main - Chạy chương trình với menu tương tác
public class Main {
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║   HỆ THỐNG QUẢN LÝ BÀI TẬP           ║");
        System.out.println("║   Chào mừng bạn đến với hệ thống!    ║");
        System.out.println("╚══════════════════════════════════════╝");
        
        // Khởi tạo và chạy menu
        Menu menu = new Menu();
        menu.chay();
    }
}

