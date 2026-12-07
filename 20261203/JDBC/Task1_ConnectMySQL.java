import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Task1_ConnectMySQL {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/schooldb?useSSL=false&serverTimezone=Asia/Shanghai";
        String user = "root";
        String password = "123456";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement()) {
            
            String sql = "SELECT VERSION(), NOW()";
            try (ResultSet rs = stmt.executeQuery(sql)) {
                if (rs.next()) {
                    System.out.println("Database Version: " + rs.getString(1));
                    System.out.println("Current Time: " + rs.getString(2));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}