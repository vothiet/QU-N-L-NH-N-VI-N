import java.util.Date;
import java.util.Scanner;
public abstract class NhanVien {
    protected String maNV;
    protected String tenNV;
    protected Date ngayVaoCoQuan;
    protected String soCM;
    public String getMaNV() { return maNV; }
    public String getTenNV() { return tenNV; }
    public void nhap(Scanner sc) { 
        System.out.print("Nhap ma NV: ");
        maNV = sc.nextLine();
        System.out.print("Nhap ten NV: ");
        tenNV = sc.nextLine();
        System.out.print("Nhap so CM: ");
        soCM = sc.nextLine();
        ngayVaoCoQuan = new Date(); 
    }
    public void xuat() {
        System.out.println("Ma NV: " + maNV);
        System.out.println("Ten NV: " + tenNV);
        System.out.println("Ngay ao CQ: " + ngayVaoCoQuan);
        System.out.println("So CM: " + soCM);
    }
    public abstract double tinhThucLinh();
    public abstract double tinhPhuCap();
}