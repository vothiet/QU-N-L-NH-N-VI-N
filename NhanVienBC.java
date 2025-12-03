import java.util.Scanner;
public class NhanVienBC extends NhanVien {
    private double heSoLuong;
    private double luongCoBan;
    public double getHeSoLuong() { return heSoLuong; }
    public double getLuongCoBan() { return luongCoBan; }

    public NhanVienBC() {}
    @Override
    public void nhap(Scanner sc) { 
        super.nhap(sc); 
        System.out.print("Nhap he so luong: ");
        heSoLuong = sc.nextDouble(); 
        sc.nextLine(); 
        System.out.print("Nhap luong co ban: ");
        luongCoBan = sc.nextDouble();
        sc.nextLine(); 
    }
    @Override
    public void xuat() {
        super.xuat();
        System.out.println("He so luong: " + heSoLuong);
        System.out.println("Luong co ban: " + luongCoBan);
    }
    @Override
    public double tinhThucLinh() {
        return heSoLuong * luongCoBan + tinhPhuCap();
    }
    @Override
    public double tinhPhuCap() {
        return luongCoBan * 0.25;
    }
}