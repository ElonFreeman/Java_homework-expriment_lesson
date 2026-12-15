import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Data access object: writes one student message into the MySQL table `message`.
 */
public class MessageDAO {

    // TODO: change these to match your own MySQL / MariaDB settings
    private static final String DB_URL = "jdbc:mysql://localhost:3306/student_db"
            + "?useUnicode=true&characterEncoding=UTF-8"
            + "&serverTimezone=Asia/Shanghai"
            + "&useSSL=false&allowPublicKeyRetrieval=true";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "123456";

    private static final String INSERT_SQL =
            "INSERT INTO message (student_name, content, create_time) VALUES (?, ?, NOW())";

    static {
        try {
            // JDBC 4+ loads the driver automatically, but loading it explicitly also works on old JDKs
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError(
                    "MySQL JDBC driver not found, please add mysql-connector-j to the classpath");
        }
    }

    /**
     * Insert one message.
     *
     * @return true if the row was inserted (executeUpdate() > 0), false otherwise
     * @throws SQLException if the database cannot be reached or the insert fails
     */
    public boolean save(String studentName, String content) throws SQLException {
        // A fresh connection per call keeps the DAO thread-safe; try-with-resources closes everything
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
            ps.setString(1, studentName);
            ps.setString(2, content);
            int rows = ps.executeUpdate();
            return rows > 0;
        }
    }
}
