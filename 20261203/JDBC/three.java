import java.sql.*;

/*connect infomation */
class connect_infos {
    static String url =     "jdbc:mysql://localhost:3306/schooldb" + "?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf8";
    static String usernm =  "root";
    static String passwd =  "123456";

} 


public class three {
    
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

    }
}
