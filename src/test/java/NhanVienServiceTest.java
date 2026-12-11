import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NhanVienServiceTest {

    private NhanVienService service;

    @BeforeEach
    void setUp() {
        service = new NhanVienService();
    }

    @Test
    void testTuoiDuoiBien17_ThrowsException() {
        NhanVien nv = new NhanVien("NV01", "Nguyen Van A", 17, 1000f, "IT");
        assertThrows(IllegalArgumentException.class, () -> service.addNhanVien(nv));
    }

    @Test
    void testTuoiBienDuoi18_Success() {
        NhanVien nv = new NhanVien("NV02", "Tran Thi B", 18, 1000f, "HR");
        assertTrue(service.addNhanVien(nv));
        assertEquals(1, service.getAll().size());
    }

    @Test
    void testTuoiTrongVungHopLe30_Success() {
        NhanVien nv = new NhanVien("NV03", "Le Van C", 30, 1500f, "QA");
        assertTrue(service.addNhanVien(nv));
    }

    @Test
    void testTuoiBienTren60_Success() {
        NhanVien nv = new NhanVien("NV04", "Pham Thi D", 60, 2000f, "Finance");
        assertTrue(service.addNhanVien(nv));
    }

    @Test
    void testTuoiTrenBien61_ThrowsException() {
        NhanVien nv = new NhanVien("NV05", "Hoang Van E", 61, 2000f, "IT");
        assertThrows(IllegalArgumentException.class, () -> service.addNhanVien(nv));
    }


    @Test
    void testMaNVTrong_ThrowsException() {
        NhanVien nv = new NhanVien("   ", "Nguyen Van A", 25, 1000f, "IT");
        assertThrows(IllegalArgumentException.class, () -> service.addNhanVien(nv));
    }

    @Test
    void testHoTenTrong_ThrowsException() {
        NhanVien nv = new NhanVien("NV06", "", 25, 1000f, "IT");
        assertThrows(IllegalArgumentException.class, () -> service.addNhanVien(nv));
    }

    @Test
    void testPhongBanNull_ThrowsException() {
        NhanVien nv = new NhanVien("NV07", "Nguyen Van A", 25, 1000f, null);
        assertThrows(IllegalArgumentException.class, () -> service.addNhanVien(nv));
    }
}