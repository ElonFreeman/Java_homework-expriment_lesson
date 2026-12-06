package JDBC;
import java.sql.*;

public class one {
    public static void main(String args[]) {
        String url =    "jdbc:mysql://localhost:3306" + "?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf8" + "&allowPublicKeyRetrieval=true";
        String usernm = "root";
        String passwd = "123456";

        Connection  conn =  null;
        Statement   stmt =  null;
        ResultSet   rs =    null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url,usernm,passwd);
            System.out.println("connect successfully");

            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT VERSION()");
            if(rs.next()) {
                System.out.println(rs.getString(1));
            }
            rs.close();

            rs = stmt.executeQuery("SELECT NOW()");
            if (rs.next()) {
                System.out.println("current_time:" + rs.getString(1));
            }

        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
