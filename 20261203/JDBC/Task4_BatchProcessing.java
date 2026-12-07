import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Task4_BatchProcessing {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/schooldb?useSSL=false&serverTimezone=Asia/Shanghai";
        String user = "root";
        String password = "123456";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String createTable = "CREATE TABLE IF NOT EXISTS book (" +
                    "book_id INT PRIMARY KEY, " +
                    "title VARCHAR(100) NOT NULL, " +
                    "author VARCHAR(50), " +
                    "publisher VARCHAR(80), " +
                    "price DECIMAL(8,2), " +
                    "stock INT)";
            try (PreparedStatement ps = conn.prepareStatement(createTable)) {
                ps.executeUpdate();
            }

            String sqlInsert = "INSERT IGNORE INTO book (book_id, title, author, publisher, price, stock) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sqlInsert)) {
                Object[][] books = {
                        {1, "Java Programming", "Author A", "Pub X", 50.00, 10},
                        {2, "Data Structures", "Author B", "Pub Y", 45.50, 5},
                        {3, "Database Systems", "Author C", "Pub Z", 60.00, 8},
                        {4, "Operating Systems", "Author D", "Pub W", 55.00, 6}
                };
                for (Object[] b : books) {
                    ps.setInt(1, (Integer) b[0]);
                    ps.setString(2, (String) b[1]);
                    ps.setString(3, (String) b[2]);
                    ps.setString(4, (String) b[3]);
                    ps.setDouble(5, (Double) b[4]);
                    ps.setInt(6, (Integer) b[5]);
                    ps.addBatch();
                }
                ps.executeBatch();
            }

            String sqlUpdateStock = "UPDATE book SET stock = stock + ? WHERE book_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sqlUpdateStock)) {
                for (int i = 1; i <= 4; i++) {
                    ps.setInt(1, 5);
                    ps.setInt(2, i);
                    ps.addBatch();
                }
                ps.executeBatch();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}