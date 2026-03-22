package Bai3;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class BedService {
    public void updateBedStatus(String inputId) {
        Connection conn = null;
        Statement stmt = null;

        try {
            conn = Bai1.DBContext.getHospitalConn();
            stmt = conn.createStatement();

            String sql = "UPDATE Beds SET bed_status = 'Occupied' WHERE bed_id = '" + inputId + "'";

            int rowsAffected = stmt.executeUpdate(sql);
            if (rowsAffected > 0) {
                System.out.println("Thành công đã cập nhật id: " + inputId);
            } else {
                System.out.println("Lỗi mã ko tồn tại");
            }

        } catch (SQLException e) {
            System.err.println("Lỗi: " + e.getMessage());
        } finally {
            Bai1.DBContext.closeAll(conn, stmt, null);
        }
    }
}