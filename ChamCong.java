public class ChamCong {
    private String maNV;
    private int thang;
    private int nam;
    private int soNgayLam;
    private int soNgayNghi;
    private int soGioOT;
    public ChamCong(String maNV, int thang, int nam) {
        this.maNV = maNV;
        this.thang = thang;
        this.nam = nam;
        this.soNgayLam = 0;
        this.soNgayNghi = 0;
        this.soGioOT = 0;
    }
    public String getMaNV() { return maNV; }
    public int getThang() { return thang; }
    public int getNam() { return nam; }
    public int getSoNgayLam() { return soNgayLam; }
    public int getSoNgayNghi() { return soNgayNghi; }
    public int getSoGioOT() { return soGioOT; }
    public void tangNgayLam(int soNgay) {
        this.soNgayLam += soNgay;
    }
    public void tangNgayNghi(int soNgay) {
        this.soNgayNghi += soNgay;
    }
    public void tangGioOT(int gio) {
        this.soGioOT += gio;
    }
    public double heSoChamCong() {
        return soNgayLam + soGioOT * 0.1 - soNgayNghi * 0.5;
    }
    public void hienThi() {
        System.out.println("Cham cong NV " + maNV + " - " + thang + "/" + nam);
        System.out.println("Ngay lam:" + soNgayLam + ", Nghi:" + soNgayNghi + ", OT:" + soGioOT);
    }
}