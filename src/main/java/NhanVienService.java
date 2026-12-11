import java.util.ArrayList;
import java.util.List;

public class NhanVienService {
    private final List<NhanVien> danhSachNhanVien = new ArrayList<>();

    public boolean addNhanVien(NhanVien nv) {
        if (nv == null) {
            throw new IllegalArgumentException("Đối tượng nhân viên không được null");
        }
        if (isNullOrBlank(nv.getMaNV())
                || isNullOrBlank(nv.getHoTen())
                || isNullOrBlank(nv.getPhongBan())) {
            throw new IllegalArgumentException("Mã NV, họ tên và phòng ban không được để trống");
        }
        if (nv.getLuong() <= 0) {
            throw new IllegalArgumentException("Lương phải lớn hơn 0");
        }
        if (nv.getTuoi() < 18 || nv.getTuoi() > 60) {
            throw new IllegalArgumentException("Tuổi nhân viên phải nằm trong khoảng 18 đến 60");
        }

        return danhSachNhanVien.add(nv);
    }

    public List<NhanVien> getAll() {
        return danhSachNhanVien;
    }

    private boolean isNullOrBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}