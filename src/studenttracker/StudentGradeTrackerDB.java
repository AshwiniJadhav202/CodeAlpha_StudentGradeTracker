package src.studenttracker;
import java.sql.*;
import java.util.Scanner;

public class StudentGradeTrackerDB {

    // Database details
    static final String URL = "jdbc:mysql://localhost:3306/student_db";
    static final String USER = "root";       // change if different
    static final String PASSWORD = "Ashwinijadhav@2"; // your MySQL password

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // 1️⃣ Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2️⃣ Create Connection
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Database Connected Successfully!");

            // 3️⃣ Insert Data
            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter grade: ");
            int grade = sc.nextInt();

            String insertSQL = "INSERT INTO grades (student_name, grade) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(insertSQL);
            ps.setString(1, name);
            ps.setInt(2, grade);
            ps.executeUpdate();

            System.out.println("✅ Grade inserted into database.");

            // 4️⃣ Fetch & Display Data
            String selectSQL = "SELECT * FROM grades";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(selectSQL);

            System.out.println("\n--- Student Grades ---");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("student_name") + " | " +
                                rs.getInt("grade") + " | " +
                                rs.getTimestamp("created_at")
                );
            }

            // 5️⃣ Close Connection
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
