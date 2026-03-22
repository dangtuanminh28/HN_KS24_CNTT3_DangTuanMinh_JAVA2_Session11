package Bai1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class DBContext {

    public static Connection getHospitalConn() throws SQLException {
        try {
            return DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital_db", "root", "cellfite90");
        } catch (SQLException e) {
          e.printStackTrace();
          return null;
        }
    }

    public static void closeAll(Connection conn, Statement stmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
            System.out.println("Đã đóng kết nối an toàn.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}

