package src.studenttracker;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;

public class StudentGradeTracker extends JFrame {

    private JTextField nameField;
    private JTextField gradeField;
    private JTextArea outputArea;

    public StudentGradeTracker() {
        setTitle("Student Grade Tracker");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Top Panel
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel nameLabel = new JLabel("Student Name:");
        nameField = new JTextField();

        JLabel gradeLabel = new JLabel("Grade:");
        gradeField = new JTextField();

        JButton addButton = new JButton("Add Grade");
        JButton fetchButton = new JButton("Fetch Grades");

        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(gradeLabel);
        panel.add(gradeField);
        panel.add(addButton);
        panel.add(fetchButton);

        // Output Area
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        add(panel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Button Actions
        addButton.addActionListener(this::addGrade);
        fetchButton.addActionListener(this::fetchGrades);
    }

    // INSERT DATA
    private void addGrade(ActionEvent e) {
        String name = nameField.getText();
        String gradeText = gradeField.getText();

        if (name.isEmpty() || gradeText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!");
            return;
        }

        try {
            int grade = Integer.parseInt(gradeText);

            Connection con = DatabaseConnection.getConnection();
            String sql = "INSERT INTO grades (student_name, grade) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, grade);
            ps.executeUpdate();

            con.close();

            JOptionPane.showMessageDialog(this, "Grade added successfully!");
            nameField.setText("");
            gradeField.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    // FETCH DATA
    private void fetchGrades(ActionEvent e) {
        outputArea.setText("");

        try {
            Connection con = DatabaseConnection.getConnection();
            String sql = "SELECT id, student_name, grade, created_at FROM grades";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            outputArea.append("ID | Name | Grade | Created At\n");
            outputArea.append("-------------------------------------------\n");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("student_name");
                int grade = rs.getInt("grade");
                Timestamp createdAt = rs.getTimestamp("created_at");

                outputArea.append(
                        id + " | " +
                                name + " | " +
                                grade + " | " +
                                createdAt + "\n"
                );
            }

            con.close();

        } catch (Exception ex) {
            outputArea.setText("Error: " + ex.getMessage());
        }
    }

    // MAIN METHOD (RUN THIS)
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StudentGradeTracker().setVisible(true);
        });
    }
}
