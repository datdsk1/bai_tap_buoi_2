import java.util.ArrayList;

// Lớp Nguoi: quản lý thông tin cá nhân
class Nguoi {
    String hoTen;
    int tuoi;
    String queQuan;
    String maSoGV;

    Nguoi(String hoTen, int tuoi, String queQuan, String maSoGV) {
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.queQuan = queQuan;
        this.maSoGV = maSoGV;
    }
}

// Lớp CBGV: kế thừa Nguoi, thêm thông tin lương
class CBGV extends Nguoi {
    double luongCung;
    double luongThuong;
    double tienPhat;

    CBGV(String hoTen, int tuoi, String queQuan, String maSoGV,
         double luongCung, double luongThuong, double tienPhat) {
        super(hoTen, tuoi, queQuan, maSoGV);
        this.luongCung = luongCung;
        this.luongThuong = luongThuong;
        this.tienPhat = tienPhat;
    }

    // Yêu cầu 4: tính lương thực lĩnh
    double thucLinh() {
        return luongCung + luongThuong - tienPhat;
    }

    void inThongTin() {
        System.out.println("Mã GV: " + maSoGV + " - Họ tên: " + hoTen
                + " - Tuổi: " + tuoi + " - Quê quán: " + queQuan
                + " - Thực lĩnh: " + thucLinh());
    }
}

public class BaiTap {
    static ArrayList<CBGV> danhSach = new ArrayList<>();

    // Yêu cầu 3: thêm giảng viên
    static void themCBGV(CBGV cb) {
        danhSach.add(cb);
    }

    // Yêu cầu 3: xóa giảng viên theo mã số
    static void xoaCBGV(String maSo) {
        for (int i = 0; i < danhSach.size(); i++) {
            if (danhSach.get(i).maSoGV.equals(maSo)) {
                danhSach.remove(i);
                System.out.println("Đã xóa giảng viên mã " + maSo);
                return;
            }
        }
        System.out.println("Không tìm thấy giảng viên mã " + maSo);
    }

    public static void main(String[] args) {
        // Thêm vài giảng viên mẫu
        themCBGV(new CBGV("Nguyễn Văn A", 35, "Hà Nội", "GV001", 8000000, 1500000, 200000));
        themCBGV(new CBGV("Trần Thị B", 29, "Đà Nẵng", "GV002", 7500000, 1000000, 0));

        // In danh sách
        System.out.println("Danh sách giảng viên:");
        for (CBGV cb : danhSach) {
            cb.inThongTin();
        }

        // Xóa thử 1 giảng viên
        xoaCBGV("GV001");

        System.out.println("Danh sách sau khi xóa:");
        for (CBGV cb : danhSach) {
            cb.inThongTin();
        }
    }
}