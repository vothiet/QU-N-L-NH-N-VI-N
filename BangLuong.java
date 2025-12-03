public class BangLuong {
    private String maNV;
    private int thang;
    private int nam;
    private double luongCoBan;
    private double phuCap;
    private double thuong;
    private double khauTru;
    private double luongThucLanh; 
    public BangLuong(String maNV, int thang, int nam) {
        this.maNV = maNV;
        this.thang = thang;
        this.nam = nam;
        this.luongCoBan = 0;
        this.phuCap = 0;
        this.thuong = 0;
        this.khauTru = 0;
        this.luongThucLanh = 0;
    }
    public void setThuong(double thuong) { this.thuong = thuong; }
    public void setKhauTru(double khauTru) { this.khauTru = khauTru; }
    public double getLuongThucLanh() { return luongThucLanh; }
    public void tinhLuong(ChamCong cc, NhanVien nv) {
        if (nv instanceof NhanVienBC) {
            NhanVienBC nvbc = (NhanVienBC) nv;
            double heSoLuong = nvbc.getHeSoLuong();
            this.luongCoBan = nvbc.getLuongCoBan();
            this.phuCap = nvbc.tinhPhuCap(); 
            double luongNgay = this.luongCoBan * heSoLuong / 26.0; 
            double luongLam = cc.getSoNgayLam() * luongNgay;
            double luongOT = cc.getSoGioOT() * (this.luongCoBan / 160.0 * 1.5);
            double tongThuNhap = luongLam + luongOT + this.phuCap + this.thuong;
            this.luongThucLanh = tongThuNhap - this.khauTru;
        } else {
            System.out.println("Loi: Khong the tinh luong vi nhan vien " + maNV + " khong phai la Bien che.");
            this.luongThucLanh = 0;
        }
    }
    public void hienThi() {
        System.out.println("===== Luong nhan vien: " + maNV + " " + thang + "/" + nam + " =====");
        System.out.println("Luong co ban (ap dung): " + String.format("%,.0f", luongCoBan) + " vnđ");
        System.out.println("Phu cap: " + String.format("%,.0f", phuCap) + " vnđ");
        System.out.println("Thuong: " + String.format("%,.0f", thuong) + " vnđ");
        System.out.println("Khau tru: " + String.format("%,.0f", khauTru) + " vnđ");
        System.out.println("----------------------------------------------");
        System.out.println("Thuc lanh: " + String.format("%,.0f", luongThucLanh) + " vnđ");
    }
}