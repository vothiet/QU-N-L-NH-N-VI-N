public class NhanVienBC extends NhanVien {
    private double heSoLuong;
    private double luongCoBan;

    public NhanVienBC() {}

    public NhanVienBC(String maNV, String tenNV, Date ngayVaoCQ, String soCM,
                      double heSoLuong, double luongCoBan) {
        super(maNV, tenNV, ngayVaoCQ, soCM);
        this.heSoLuong = heSoLuong;
        this.luongCoBan = luongCoBan;
    }

    @Override
    public void nhap() {
        super.nhap();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập hệ số lương: ");
        heSoLuong = sc.nextDouble();
        System.out.print("Nhập lương cơ bản: ");
        luongCoBan = sc.nextDouble();
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.println("Hệ số lương: " + heSoLuong);
        System.out.println("Lương cơ bản: " + luongCoBan);
    }

    @Override
    public double tinhThucLinh() {
        return heSoLuong * luongCoBan + tinhPhuCap();
    }

    @Override
    public double tinhPhuCap() {
        return luongCoBan * 0.25; // tạm
    }
}
