package src.studenttracker;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddStudentGrade {

    public static void addGrade(String name, int grade) {
        try {
            Connection con = DatabaseConnection.getConnection();

            String sql =
                    "INSERT INTO grades (student_name, grade) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, grade);

            ps.executeUpdate();
            con.close();

            System.out.println("Grade saved successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
