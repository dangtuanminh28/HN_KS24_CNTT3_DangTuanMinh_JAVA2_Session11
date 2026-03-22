package Bai4;

public class MainBai4 {
    static void main() {
        PatientSecurityService service = new PatientSecurityService();

        System.out.println("---Tìm kiếm hợp lệ---");
        service.findPatientSafe("Minh");

        System.out.println("--- Hacker tấn công ---");
        String hackerInput = "' OR '1'='1";
        service.findPatientSafe(hackerInput);
    }
}

/*
Câu lệnh gốc trong code:
"SELECT * FROM Patients WHERE name = '" + name + "'"

Câu lệnh sau khi bị nối chuỗi (Injection):
SELECT name FROM Patients WHERE name = '' OR '1'='1'

Tại sao lại lộ hết dữ liệu?

Trong logic SQL, toán tử OR sẽ ưu tiên kết quả đúng.

Biểu thức '1'='1' là một sự thật hiển nhiên (luôn luôn True).

Vì WHERE (tên trống) OR (Luôn Đúng), nên kết quả cuối cùng của mệnh đề WHERE là True cho mọi dòng trong bảng.

Hệ thống hiểu lầm rằng bác sĩ muốn lấy "Tất cả bệnh nhân", dẫn đến lộ thông tin toàn bộ bệnh viện.
 */
