package src.studenttracker;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;

public class FetchGrades {

    public static void fetchAll() {
        try {
            Connection con = DatabaseConnection.getConnection();

            String sql = "SELECT id, student_name, grade, created_at FROM grades";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\n--- Student Grades ---");

            boolean found = false;

            while (rs.next()) {
                found = true;

                int id = rs.getInt("id");
                String name = rs.getString("student_name");
                int grade = rs.getInt("grade");
                Timestamp createdAt = rs.getTimestamp("created_at");

                System.out.println(
                        "ID: " + id +
                                " | Name: " + name +
                                " | Grade: " + grade +
                                " | Added On: " + createdAt
                );
            }

            if (!found) {
                System.out.println("No student records found.");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
