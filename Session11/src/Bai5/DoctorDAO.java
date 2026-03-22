package Bai5;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DoctorDAO {
    public void getAllDoctors() {
        String SQL = "SELECT DOCTOR_ID, FULL_NAME, SPECIALIZATION FROM DOCTORS";
        try (Connection conn = Bai1.DBContext.getHospitalConn();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(SQL)) {

            System.out.println("\n--- Danh sách bác sĩ trực ca ---");
            while (rs.next()) {
                System.out.printf("Mã số: %s | Họ tên: %s | Chuyên khoa: %s\n",
                        rs.getString("DOCTOR_ID"),
                        rs.getString("FULL_NAME"),
                        rs.getString("SPECIALIZATION"));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi truy vấn dữ liệu: " + e.getMessage());
        }
    }

    public void addDoctor(Doctor d) {
        String SQL = "INSERT INTO DOCTORS (DOCTOR_ID, FULL_NAME, SPECIALIZATION) VALUES (?, ?, ?)";
        try (Connection conn = Bai1.DBContext.getHospitalConn();
             PreparedStatement pstmt = conn.prepareStatement(SQL)) {

            pstmt.setString(1, d.getId());
            pstmt.setString(2, d.getName());
            pstmt.setString(3, d.getSpec());

            int row = pstmt.executeUpdate();
            if (row > 0) {
                System.out.println("Đã thêm bác sĩ thành công.");
            }
        } catch (SQLException e) {
            System.err.println("Lỗi: Mã bác sĩ đã tồn tại!");
        }
    }

    public void statisticBySpec() {
        String SQL = "SELECT SPECIALIZATION, COUNT(DOCTOR_ID) AS TOTAL FROM DOCTORS GROUP BY SPECIALIZATION";
        try (Connection conn = Bai1.DBContext.getHospitalConn();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(SQL)) {

            System.out.println("\n--- Thống kê số lượng theo chuyên khoa ---");
            while (rs.next()) {
                System.out.println("Chuyên khoa: " + rs.getString("SPECIALIZATION") +
                        " | Số lượng: " + rs.getInt("TOTAL") + " bác sĩ");
            }
        } catch (SQLException e) {
            System.err.println("Lỗi thống kê: " + e.getMessage());
        }
    }
}