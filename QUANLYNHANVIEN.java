import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class QuanLyNhanVien implements IReadWrite {

    private HashMap<String, NhanVien> danhSachNV = new HashMap<>();

    public void nhapNV() {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Nhân viên biên chế");
        System.out.print("Chọn loại NV: ");
        int loai = sc.nextInt();
        sc.nextLine();

        NhanVien nv = null;

        switch (loai) {
            case 1:
                nv = new NhanVienBC();
                break;
            default:
                System.out.println("Loại không hợp lệ");
                return;
        }

        nv.nhap();
        danhSachNV.put(nv.maNV, nv);
    }

    public void xuatNV() {
        for (Map.Entry<String, NhanVien> entry : danhSachNV.entrySet()) {
            entry.getValue().xuat();
            System.out.println("------------------");
        }
    }

    public void xoaNV(String ma) {
        if (danhSachNV.remove(ma) != null)
            System.out.println("Đã xóa NV: " + ma);
        else
            System.out.println("Không tìm thấy NV");
    }

    public NhanVien timNV(String ma) {
        return danhSachNV.get(ma);
    }

    public double tinhTongLuong() {
        double sum = 0;
        for (NhanVien nv : danhSachNV.values()) {
            sum += nv.tinhThucLinh();
        }
        return sum;
    }

    public void thongKe() {
        System.out.println("Tổng lương: " + tinhTongLuong());
    }

    @Override
    public void readData() {
        System.out.println("Đọc file (chưa triển khai)...");
    }

    @Override
    public void writeData() {
        System.out.println("Ghi file (chưa triển khai)...");
    }
}
