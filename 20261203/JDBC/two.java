package JDBC;
import java.sql.*;

/*connect infomations */
class connect_infos {
    static String url =     "jdbc:mysql://localhost:3306/schooldb" + "?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf8";
    static String usernm =  "root";
    static String passwd =  "123456";

}


public class two {

    public static void printResultSet(ResultSet rs) throws SQLException {
        ResultSetMetaData meta = rs.getMetaData();
        int colCount = meta.getColumnCount();
        boolean hasData = false;

        while (rs.next()) {
            hasData = true;
            for (int i = 1; i <= colCount; i++) {
                System.out.print(meta.getColumnName(i) + "=" + rs.getString(i) + "\t");
            }
            System.out.println();
        }
        if (!hasData) {
            System.out.println("(no record matched)");
        }
    }

    public static void main(String args[]) {

        /*key interfaces */
        Connection  conn=    null;
        Statement   stmt=   null;
        ResultSet   rs=     null;

        try {
            /*load driver */
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(connect_infos.url,connect_infos.usernm,connect_infos.passwd);
            System.out.println("connect successfully");

            /*opreating */
            stmt = conn.createStatement();
            System.out.println("Query one");
            rs = stmt.executeQuery("select * from student where student_id='1001'");
            printResultSet(rs);
            System.out.println("Query two");
            rs = stmt.executeQuery("select * from student where major='CS'");
            printResultSet(rs);
            System.out.println("Query three");
            rs = stmt.executeQuery("select * from student where age >= 20 and age < 23");
            printResultSet(rs);
            System.out.println("Query four");
            rs = stmt.executeQuery("select * from student");
            printResultSet(rs);
            
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
