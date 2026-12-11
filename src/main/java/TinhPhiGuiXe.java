public class TinhPhiGuiXe {
    public double calculateFee(double Gio) {
        if (Gio <= 0 || Gio > 24) {
            throw new IllegalArgumentException("Số giờ gửi phải lớn hơn 0 và không vượt quá 24 giờ");
        }
        if (Gio <= 2) {
            return 5000;
        }
        if (Gio <= 8) {
            return 10000;
        }
        return 20000;
    }
}
