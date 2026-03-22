package Bai2;

public class MainBai2 {
    public static void main(String[] args) {
        MedicineService service = new MedicineService();
        service.printInventoryReport();
    }
}

/*
Tại sao if không đủ để "in danh sách"?
Lệnh if chỉ kiểm tra và đẩy con trỏ xuống dòng đầu tiên rồi dừng lại.

Vì vậy, dược sĩ chỉ thấy được 1 loại thuốc duy nhất, toàn bộ danh sách phía sau bị bỏ qua. Để in hết, bắt buộc phải dùng vòng lặp while để ép con trỏ đi tiếp.

2. Con trỏ ResultSet thay đổi thế nào sau mỗi lần next()?
Ban đầu: Con trỏ đứng ở vị trí 0 (Before First) - chưa có dữ liệu.

Gọi next() lần 1: Con trỏ nhảy xuống Dòng 1.

Gọi next() lần 2: Con trỏ nhảy xuống Dòng 2.

Cứ thế: Mỗi lần gọi next(), con trỏ tiến thêm 1 dòng từ trên xuống dưới cho đến khi hết bảng (trả về false).
 */