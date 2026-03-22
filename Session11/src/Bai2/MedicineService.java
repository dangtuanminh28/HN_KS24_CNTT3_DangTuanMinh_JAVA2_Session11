package Bai2;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class MedicineService {
    public void printInventoryReport() {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = Bai1.DBContext.getHospitalConn();
            stmt = conn.createStatement();

            String sql = "SELECT medicine_name, stock FROM Medicines";
            rs = stmt.executeQuery(sql);
            System.out.println("Danh sách thuốc");
            if (!rs.isBeforeFirst()) {
                System.out.println("Danh sách rỗng");
            } else {
                while (rs.next()) {
                    String name = rs.getString("medicine_name");
                    int quantity = rs.getInt("stock");
                    System.out.println("Tên thuốc: " + name + " - Số lượng: " + quantity);
                }
            }

        } catch (SQLException e) {
            System.err.println("Lỗi: " + e.getMessage());
        } finally {
            Bai1.DBContext.closeAll(conn, stmt, rs);
        }
    }
}