import java.util.Scanner;

public class TestQuanLyNhanVien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        QuanLyNhanVien ql = new QuanLyNhanVien(); 

        int choice;
        do {
          System.out.println("\n===== MENU QUAN LY NHAN VIEN ====="); 
          System.out.println("1. Nhap nhan vien"); 
          System.out.println("2. Xuat danh sach nhan vien"); 
          System.out.println("3. Thong Ke Tong Luong"); 
          System.out.println("4. Quan ly Luong/Cham cong (TINH TOAN)"); 
          System.out.println("0. Thoat"); 
          System.out.print("Chon chuc nang: "); 
            try {
                choice = sc.nextInt();
                sc.nextLine(); 
            } catch (Exception e) {
                System.out.println("Lua Chon khong hop le , vui long nhap so.");
                sc.nextLine();
                choice = -1; 
                continue;
            }
            switch (choice) {
                case 1:
                    ql.nhapNV(sc); 
                    break;
                case 2:
                    ql.xuatNV(); 
                    break;
                case 3:
                    ql.thongKe(); 
                    break;
                case 4:
                    System.out.print("Nhap ma NV can cham cong /tinh luong: ");
                    String ma = sc.nextLine();
                    NhanVien nv = ql.timNV(ma);
                    if (nv instanceof NhanVienBC) {
                        ChamCong cc = new ChamCong(nv.getMaNV(), 12, 2024);
                        cc.tangNgayLam(20);
                        cc.tangGioOT(5);
                        cc.hienThi();
                        BangLuong bl = new BangLuong(nv.getMaNV(), 12, 2024);
                        bl.setThuong(1000000); 
                        bl.setKhauTru(500000);
                        bl.tinhLuong(cc, nv);
                        bl.hienThi();
                    } else if (nv != null) {
                        System.out.println("Chuc nang nay chi ap dung cho Nhan vien Bien che (BC) hien tai.");
                    } else {
                        System.out.println("Khong tim thay nhan vien co ma: " + ma);
                    }
                    break;
                case 0:
                    System.out.println("Tam biet!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le.");
            }
        } while (choice != 0);
        sc.close(); 
    }
}