import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class Task3_CRUDTransaction {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/schooldb?useSSL=false&serverTimezone=Asia/Shanghai";
        String user = "root";
        String password = "123456";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS major_statistics (major VARCHAR(50) PRIMARY KEY, student_count INT)");
                stmt.executeUpdate("INSERT IGNORE INTO major_statistics (major, student_count) VALUES ('Computer Science', 2), ('Software Engineering', 2), ('Data Science', 1)");
            }

            String sqlInsert = "INSERT INTO student (student_id, name, gender, age, major) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sqlInsert)) {
                ps.setInt(1, 1006);
                ps.setString(2, "Sun Li");
                ps.setString(3, "Female");
                ps.setInt(4, 21);
                ps.setString(5, "Data Science");
                ps.executeUpdate();
            }

            String sqlUpdate = "UPDATE student SET major = ? WHERE student_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sqlUpdate)) {
                ps.setString(1, "Software Engineering");
                ps.setInt(2, 1001);
                ps.executeUpdate();
            }

            String sqlDelete = "DELETE FROM student WHERE student_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sqlDelete)) {
                ps.setInt(1, 1006);
                ps.executeUpdate();
            }

            conn.setAutoCommit(false);
            try {
                String sqlUpdateStudent = "UPDATE student SET major = ? WHERE student_id = ?";
                try (PreparedStatement ps = conn.prepareStatement(sqlUpdateStudent)) {
                    ps.setString(1, "Software Engineering");
                    ps.setInt(2, 1001);
                    ps.executeUpdate();
                }

                String sqlMinusCount = "UPDATE major_statistics SET student_count = student_count - 1 WHERE major = ?";
                try (PreparedStatement ps = conn.prepareStatement(sqlMinusCount)) {
                    ps.setString(1, "Computer Science");
                    ps.executeUpdate();
                }

                String sqlPlusCount = "UPDATE major_statistics SET student_count = student_count + 1 WHERE major = ?";
                try (PreparedStatement ps = conn.prepareStatement(sqlPlusCount)) {
                    ps.setString(1, "Software Engineering");
                    ps.executeUpdate();
                }

                conn.commit();
                System.out.println("Transaction committed successfully.");
            } catch (Exception e) {
                conn.rollback();
                System.out.println("Transaction rolled back.");
            } finally {
                conn.setAutoCommit(true);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}