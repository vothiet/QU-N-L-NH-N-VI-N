import java.util.ArrayList;
import java.util.List;
public class PhongBan {
    private String maPB;
    private String tenPB;
    private String chiNhanh;
    private List<NhanVien> danhSachNV;
    public PhongBan(String maPB, String tenPB, String chiNhanh) {
        this.maPB = maPB;
        this.tenPB = tenPB;
        this.chiNhanh = chiNhanh;
        this.danhSachNV = new ArrayList<>();
    }
    public String getMaPB() { return maPB; }
    public void setMaPB(String maPB) { this.maPB = maPB; }
    public String getTenPB() { return tenPB; }
    public void setTenPB(String tenPB) { this.tenPB = tenPB; }
    public String getChiNhanh() { return chiNhanh; }
    public void setChiNhanh(String chiNhanh) { this.chiNhanh = chiNhanh; }
    public List<NhanVien> getDanhSachNV() { return danhSachNV; }

    /**
     * Thêm nhân viên vào phòng ban nếu chưa tồn tại.
     * @param nv Đối tượng NhanVien
     */
    public void themNhanVien(NhanVien nv) {
        // Giả sử maNV là duy nhất và dùng để kiểm tra sự tồn tại
        boolean exists = danhSachNV.stream()
            .anyMatch(n -> n.maNV.equals(nv.maNV));

        if (!exists) {
            danhSachNV.add(nv);
        } else {
            System.out.println("Nhan vien co ma " + nv.maNV + " đa ton tai trong phong ban.");
        }
    }
    /**
     * Xóa nhân viên khỏi phòng ban theo mã.
     * @param maNV Mã nhân viên cần xóa
     */
    public void xoaNhanVien(String maNV) {
        // Sử dụng removeIf để xóa theo điều kiện
        boolean removed = danhSachNV.removeIf(nv -> nv.maNV.equals(maNV));

        if (removed) {
            System.out.println("Đa xoa nhan vien " + maNV + " khoi phong ban " + tenPB);
        } else {
            System.out.println("Khong tim thay nhan vien " + maNV + " trong phong ban.");
        }
    }
    public void hienThiDSNhanVien() {
        System.out.println("===== DANH SACH NHAN VIEN PHONG: " + tenPB + " =====");
        if (danhSachNV.isEmpty()) {
            System.out.println("Phong ban chua co nhan vien nao.");
            return;
        }
        for (NhanVien nv : danhSachNV) {
            System.out.println(nv.maNV + " - " + nv.tenNV + " (Loại: " + nv.getClass().getSimpleName() + ")");
        }
    }
}