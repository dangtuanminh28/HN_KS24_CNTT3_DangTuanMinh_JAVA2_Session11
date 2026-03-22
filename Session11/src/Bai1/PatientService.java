package Bai1;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class PatientService {
    public void findPatientById(int id) {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBContext.getHospitalConn();
            stmt = conn.createStatement();

            String sql = "SELECT id, name, phone, address FROM Patients WHERE id = " + id;

            rs = stmt.executeQuery(sql);

            if (!rs.isBeforeFirst()) {
                System.out.println("Không tìm thấy bệnh nhân ID: " + id);
            } else {
                int patientId = rs.getInt("id");
                String name = rs.getString("name");
                String phone = rs.getString("phone");

                System.out.println("--- Thông tin bệnh nhân ---");
                System.out.println("ID: " + patientId);
                System.out.println("Họ tên: " + name);
                System.out.println("SĐT: " + phone);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi truy vấn: " + e.getMessage());
        } finally {
            DBContext.closeAll(conn, stmt, rs);
        }
    }
}