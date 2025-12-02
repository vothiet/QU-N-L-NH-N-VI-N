import java.util.Date;
import java.util.Scanner;

public abstract class NhanVien {
    protected String maNV;
    protected String tenNV;
    protected Date ngayVaoCoQuan;
    protected String soCM;

    public NhanVien() {}

    public NhanVien(String maNV, String tenNV, Date ngayVaoCoQuan, String soCM) {
        this.maNV = maNV;
        this.tenNV = tenNV;
        this.ngayVaoCoQuan = ngayVaoCoQuan;
        this.soCM = soCM;
    }

    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã NV: ");
        maNV = sc.nextLine();
        System.out.print("Nhập tên NV: ");
        tenNV = sc.nextLine();
        System.out.print("Nhập số CM: ");
        soCM = sc.nextLine();
        ngayVaoCoQuan = new Date(); // tạm thời
    }

    public void xuat() {
        System.out.println("Mã NV: " + maNV);
        System.out.println("Tên NV: " + tenNV);
        System.out.println("Ngày vào CQ: " + ngayVaoCoQuan);
        System.out.println("Số CM: " + soCM);
    }

    public int tinhNamVao() {
        return ngayVaoCoQuan.getYear() + 1900;
    }

    public abstract double tinhThucLinh();
    public abstract double tinhPhuCap();
}
