import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Task2_QueryOperations {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/schooldb?useSSL=false&serverTimezone=Asia/Shanghai";
        String user = "root";
        String password = "123456";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            try (Statement stmt = conn.createStatement()) {
                String createTable = "CREATE TABLE IF NOT EXISTS student (" +
                        "student_id INT PRIMARY KEY, " +
                        "name VARCHAR(30) NOT NULL, " +
                        "gender VARCHAR(10), " +
                        "age INT, " +
                        "major VARCHAR(50))";
                stmt.executeUpdate(createTable);

                String insertData = "INSERT IGNORE INTO student (student_id, name, gender, age, major) VALUES " +
                        "(1001, 'Zhang Ming', 'Male', 20, 'Computer Science'), " +
                        "(1002, 'Li Hua', 'Female', 21, 'Software Engineering'), " +
                        "(1003, 'Wang Qiang', 'Male', 22, 'Computer Science'), " +
                        "(1004, 'Liu Fang', 'Female', 20, 'Data Science'), " +
                        "(1005, 'Zhao Min', 'Female', 23, 'Software Engineering')";
                stmt.executeUpdate(insertData);
            }

            System.out.println("--- All Students ---");
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT * FROM student")) {
                while (rs.next()) {
                    System.out.println(rs.getInt("student_id") + " | " + rs.getString("name") + " | " + rs.getString("gender") + " | " + rs.getInt("age") + " | " + rs.getString("major"));
                }
            }

            System.out.println("--- Query by ID (1001) ---");
            String sqlId = "SELECT * FROM student WHERE student_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sqlId)) {
                ps.setInt(1, 1001);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        System.out.println(rs.getInt("student_id") + " | " + rs.getString("name"));
                    }
                }
            }

            System.out.println("--- Query by Major (Computer Science) ---");
            String sqlMajor = "SELECT * FROM student WHERE major = ?";
            try (PreparedStatement ps = conn.prepareStatement(sqlMajor)) {
                ps.setString(1, "Computer Science");
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        System.out.println(rs.getInt("student_id") + " | " + rs.getString("name"));
                    }
                }
            }

            System.out.println("--- Query by Age Range (20-21) ---");
            String sqlAge = "SELECT * FROM student WHERE age BETWEEN ? AND ?";
            try (PreparedStatement ps = conn.prepareStatement(sqlAge)) {
                ps.setInt(1, 20);
                ps.setInt(2, 21);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        System.out.println(rs.getInt("student_id") + " | " + rs.getString("name") + " | " + rs.getInt("age"));
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}