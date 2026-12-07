import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Task5_MultipleOperations {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/schooldb?useSSL=false&serverTimezone=Asia/Shanghai";
        String user = "root";
        String password = "123456";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String createTable = "CREATE TABLE IF NOT EXISTS borrow (" +
                    "borrow_id INT PRIMARY KEY AUTO_INCREMENT, " +
                    "student_id INT NOT NULL, " +
                    "book_id INT NOT NULL, " +
                    "borrow_date DATE NOT NULL, " +
                    "return_date DATE, " +
                    "status VARCHAR(20), " +
                    "FOREIGN KEY (student_id) REFERENCES student(student_id), " +
                    "FOREIGN KEY (book_id) REFERENCES book(book_id))";
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate(createTable);
            }

            conn.setAutoCommit(false);
            try {
                int studentId = 1002;
                int bookId = 1;

                boolean studentExists = false;
                try (PreparedStatement ps = conn.prepareStatement("SELECT student_id FROM student WHERE student_id = ?")) {
                    ps.setInt(1, studentId);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) studentExists = true;
                    }
                }

                boolean bookAvailable = false;
                try (PreparedStatement ps = conn.prepareStatement("SELECT stock FROM book WHERE book_id = ?")) {
                    ps.setInt(1, bookId);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next() && rs.getInt("stock") > 0) bookAvailable = true;
                    }
                }

                if (studentExists && bookAvailable) {
                    try (PreparedStatement ps = conn.prepareStatement("INSERT INTO borrow (student_id, book_id, borrow_date, status) VALUES (?, ?, CURDATE(), 'Borrowed')")) {
                        ps.setInt(1, studentId);
                        ps.setInt(2, bookId);
                        ps.executeUpdate();
                    }
                    try (PreparedStatement ps = conn.prepareStatement("UPDATE book SET stock = stock - 1 WHERE book_id = ?")) {
                        ps.setInt(1, bookId);
                        ps.executeUpdate();
                    }
                    conn.commit();
                } else {
                    conn.rollback();
                }
            } catch (Exception e) {
                conn.rollback();
            } finally {
                conn.setAutoCommit(true);
            }

            conn.setAutoCommit(false);
            try {
                int studentId = 1002;
                int bookId = 1;
                boolean returned = false;

                try (PreparedStatement ps = conn.prepareStatement("UPDATE borrow SET return_date = CURDATE(), status = 'Returned' WHERE student_id = ? AND book_id = ? AND status = 'Borrowed'")) {
                    ps.setInt(1, studentId);
                    ps.setInt(2, bookId);
                    if (ps.executeUpdate() > 0) returned = true;
                }

                if (returned) {
                    try (PreparedStatement ps = conn.prepareStatement("UPDATE book SET stock = stock + 1 WHERE book_id = ?")) {
                        ps.setInt(1, bookId);
                        ps.executeUpdate();
                    }
                    conn.commit();
                } else {
                    conn.rollback();
                }
            } catch (Exception e) {
                conn.rollback();
            } finally {
                conn.setAutoCommit(true);
            }

            try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT s.student_id, s.name, b.book_id, b.title, br.borrow_date " +
                    "FROM student s " +
                    "JOIN borrow br ON s.student_id = br.student_id " +
                    "JOIN book b ON br.book_id = b.book_id " +
                    "WHERE s.student_id = ? AND br.status = 'Borrowed'")) {
                ps.setInt(1, 1002);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        System.out.println(rs.getInt("student_id") + " | " + rs.getString("name") + " | " + rs.getInt("book_id") + " | " + rs.getString("title") + " | " + rs.getString("borrow_date"));
                    }
                }
            }

            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(
                    "SELECT s.name, b.title, br.borrow_date, br.return_date, br.status " +
                    "FROM borrow br " +
                    "JOIN student s ON br.student_id = s.student_id " +
                    "JOIN book b ON br.book_id = b.book_id")) {
                while (rs.next()) {
                    System.out.println(rs.getString("name") + " | " + rs.getString("title") + " | " + rs.getString("borrow_date") + " | " + rs.getString("return_date") + " | " + rs.getString("status"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}