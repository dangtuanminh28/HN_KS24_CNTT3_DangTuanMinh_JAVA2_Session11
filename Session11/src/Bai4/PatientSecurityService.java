package Bai4;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class PatientSecurityService {
    public void findPatientSafe(String patientName) {
        try {
            Connection conn = Bai1.DBContext.getHospitalConn();
            Statement stmt = conn.createStatement();

            String sanitizedName = patientName.replace("'", "")
                    .replace("--", "")
                    .replace(";", "");

            String sql = "SELECT name FROM Patients WHERE full_name = '" + sanitizedName + "'";

            System.out.println("SQL thuc te: " + sql);
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                System.out.println("Bệnh nhân: " + rs.getString("full_name"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}