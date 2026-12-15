import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

class connect_infos {
    static String url = "jdbc:mysql://localhost:3306/schooldb?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=UTF-8";
    static String user = "root";
    static String passwd = "123456";
}

public class learning {
    public static void main(String[] args) {
        String sql = "SELECT student_id, name, gender, age FROM student WHERE major = ?";

        // try-with-resources：Connection 和 PreparedStatement 同一作用域，用完自动逆序关闭
        try (Connection conn = DriverManager.getConnection(
                connect_infos.url, connect_infos.user, connect_infos.passwd);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            System.out.println("connect successfully " + conn);

            ps.setString(1, "CS");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println(
                            rs.getLong("student_id") + "\t"
                            + rs.getString("name") + "\t"
                            + rs.getString("gender") + "\t"
                            + rs.getInt("age"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
