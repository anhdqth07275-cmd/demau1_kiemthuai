import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhPhiGuiXeTest {

    private TinhPhiGuiXe calculator;

    @BeforeEach
    void setUp() {
        calculator = new TinhPhiGuiXe();
    }

    @Test
    void testInvalidHoursZero_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateFee(0));
    }

    @Test
    void testInvalidHoursNegative_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateFee(-2.5));
    }

    @Test
    void testValidHoursUpTo2_BoundaryAndPartition() {
        assertEquals(5000, calculator.calculateFee(1.0));
        assertEquals(5000, calculator.calculateFee(2.0));
    }

    @Test
    void testValidHoursUpTo8_BoundaryAndPartition() {
        assertEquals(10000, calculator.calculateFee(2.1));
        assertEquals(10000, calculator.calculateFee(5.0));
        assertEquals(10000, calculator.calculateFee(8.0));
    }

    @Test
    void testValidHoursUpTo24_BoundaryAndPartition() {
        assertEquals(20000, calculator.calculateFee(8.1));
        assertEquals(20000, calculator.calculateFee(15.0));
        assertEquals(20000, calculator.calculateFee(24.0));
    }

    @Test
    void testInvalidHoursOver24_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateFee(24.1));
    }
}