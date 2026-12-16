import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

public class SubmitAssignment {

    public static void showDialog(Student student) {
        // 1. Ask for Assignment ID
        String assignmentId = JOptionPane.showInputDialog(null, "Enter Assignment ID (e.g., ASG01):", "Submit Assignment", JOptionPane.QUESTION_MESSAGE);
        if (assignmentId == null || assignmentId.trim().isEmpty()) return;

        // 2. Ask for Submission URL/Link
        String content = JOptionPane.showInputDialog(null, "Enter Submission URL/Link:", "Submit Assignment", JOptionPane.QUESTION_MESSAGE);
        if (content == null || content.trim().isEmpty()) return;

        // Save to database
        saveSubmission(student.getStudentId(), assignmentId.trim(), content.trim());
    }

    private static void saveSubmission(String studentId, String assignmentId, String content) {
        // Query to get BOTH teacher_id and course_id from the assignment table
        String findAsgQuery = "SELECT teacher_id, course_id FROM assignment WHERE id = ?";
        
        String checkQuery = "SELECT 1 FROM submission WHERE student_id = ? AND assignment_id = ?";
        
        String insertQuery = "INSERT INTO submission (teacher_id, content, submission_date, status, assignment_id, course_id, student_id) VALUES (?, ?, ?, 'SUBMITTED', ?, ?, ?)";
        String updateQuery = "UPDATE submission SET content = ?, submission_date = ?, status = 'SUBMITTED', course_id = ? WHERE student_id = ? AND assignment_id = ?";

        try (Connection conn = DatabaseConnection.getConnection()) {
            String teacherId = null;
            String courseId = null;
            
            // STEP 1: Fetch teacher_id and course_id from the assignment table
            try (PreparedStatement ps = conn.prepareStatement(findAsgQuery)) {
                ps.setString(1, assignmentId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        teacherId = rs.getString("teacher_id");
                        courseId = rs.getString("course_id");
                    } else {
                        JOptionPane.showMessageDialog(null, "Assignment ID '" + assignmentId + "' not found in database.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }
            }

            // SAFETY CHECK: If the assignment table has NULL for course_id, stop.
            if (courseId == null || courseId.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, 
                        "Database Error: The assignment '" + assignmentId + "' is missing a Course ID in the assignment table.", 
                        "Data Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // STEP 2: Check if the student already submitted this assignment
            boolean exists = false;
            try (PreparedStatement ps = conn.prepareStatement(checkQuery)) {
                ps.setString(1, studentId);
                ps.setString(2, assignmentId);
                try (ResultSet rs = ps.executeQuery()) {
                    exists = rs.next();
                }
            }

            Timestamp now = new Timestamp(System.currentTimeMillis());

            // STEP 3: Insert or Update
            if (exists) {
                int confirm = JOptionPane.showConfirmDialog(null, "You have already submitted this assignment. Do you want to overwrite it?", "Overwrite Submission", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    try (PreparedStatement ps = conn.prepareStatement(updateQuery)) {
                        ps.setString(1, content);
                        ps.setTimestamp(2, now);
                        ps.setString(3, courseId); // Saves the courseId fetched from assignment table
                        ps.setString(4, studentId);
                        ps.setString(5, assignmentId);
                        ps.executeUpdate();
                        JOptionPane.showMessageDialog(null, "Submission updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            } else {
                try (PreparedStatement ps = conn.prepareStatement(insertQuery)) {
                    ps.setString(1, teacherId);
                    ps.setString(2, content);
                    ps.setTimestamp(3, now);
                    ps.setString(4, assignmentId);
                    ps.setString(5, courseId); // Saves the courseId fetched from assignment table
                    ps.setString(6, studentId);
                    ps.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Assignment submitted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                }
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}