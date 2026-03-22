package Bai5;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DoctorDAO dao = new DoctorDAO();
        int choice = 0;

        while (true) {
            System.out.println("""
                    Hệ thống quản lý danh sách
                    1. Xem danh sách bác sĩ
                    2. Thêm bác sĩ mới vào hệ thống
                    3. Thống kê bác sĩ theo chuyên khoa
                    4. Thoát chương trình
                    Vui lòng chọn chức năng (1-4): 
                    """);
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Cảnh báo: Bạn phải nhập chữ số từ 1 đến 4!");
                continue;
            }

            switch (choice) {
                case 1:
                    dao.getAllDoctors();
                    break;
                case 2:
                    System.out.print("Nhập mã bác sĩ (ví dụ: DR01): ");
                    String id = sc.nextLine();
                    System.out.print("Nhập họ và tên bác sĩ: ");
                    String name = sc.nextLine();
                    System.out.print("Nhập chuyên khoa đào tạo: ");
                    String spec = sc.nextLine();
                    dao.addDoctor(new Doctor(id, name, spec));
                    break;
                case 3:
                    dao.statisticBySpec();
                    break;
                case 4:
                    System.out.println("Thoát chương trình");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        }
    }
}