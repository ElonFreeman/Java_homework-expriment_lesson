import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;

/**
 * Student Message Submission System - Server side
 *
 * Protocol (UTF-8, line based):
 *   Client -> Server : line 1 = student name
 *                      line 2 = message content
 *   Server -> Client : one line, either
 *                      "Message submitted successfully"
 *                      "Message submission failed..." (with a reason)
 *
 * Every accepted socket is handled in its own thread, so several clients can
 * submit messages at the same time.
 */
public class MessageServer {

    private static final int PORT = 9000;
    private static final int MAX_NAME_LENGTH = 30;      // VARCHAR(30)
    private static final int MAX_CONTENT_LENGTH = 200;  // VARCHAR(200)

    public static void main(String[] args) throws IOException {
        try (ServerSocket server = new ServerSocket(PORT)) {
            System.out.println("Message server started, listening on port " + PORT + " ...");
            while (true) {
                Socket socket = server.accept();
                System.out.println("Client connected: " + socket.getRemoteSocketAddress());
                // [4] One dedicated thread per client connection
                new Thread(new ClientHandler(socket)).start();
            }
        }
    }

    /** Handles one client connection; a client may submit several messages in a row */
    static class ClientHandler implements Runnable {

        private final Socket socket;

        ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            String remote = String.valueOf(socket.getRemoteSocketAddress());
            try (Socket s = socket;
                 BufferedReader in = new BufferedReader(
                         new InputStreamReader(s.getInputStream(), StandardCharsets.UTF_8));
                 PrintWriter out = new PrintWriter(
                         new OutputStreamWriter(s.getOutputStream(), StandardCharsets.UTF_8), true)) {

                String studentName;
                while ((studentName = in.readLine()) != null) {
                    String content = in.readLine();
                    if (content == null) {
                        break;                       // client closed the connection mid-request
                    }
                    String response = handleMessage(studentName, content);
                    System.out.println(Thread.currentThread().getName() + " <- " + remote
                            + " | name=\"" + studentName.trim() + "\" | response=\"" + response + "\"");
                    out.println(response);
                }
            } catch (IOException e) {
                // An error on one connection must not stop the server
                System.out.println("Connection error with " + remote + ": " + e.getMessage());
            }
            System.out.println("Client disconnected: " + remote);
        }
    }

    /**
     * Validate the message and write it to the database.
     * Never throws: every failure becomes a readable "Message submission failed..." string.
     */
    static String handleMessage(String rawName, String rawContent) {
        String name = rawName == null ? "" : rawName.trim();
        String content = rawContent == null ? "" : rawContent.trim();

        if (name.isEmpty()) {
            return "Message submission failed: student name cannot be empty";
        }
        if (content.isEmpty()) {
            return "Message submission failed: message content cannot be empty";
        }
        // Use code points so that a Chinese character or emoji counts as one character
        if (name.codePointCount(0, name.length()) > MAX_NAME_LENGTH) {
            return "Message submission failed: student name is too long (max "
                    + MAX_NAME_LENGTH + " characters)";
        }
        if (content.codePointCount(0, content.length()) > MAX_CONTENT_LENGTH) {
            return "Message submission failed: message content is too long (max "
                    + MAX_CONTENT_LENGTH + " characters)";
        }

        try {
            boolean saved = new MessageDAO().save(name, content);
            if (saved) {
                return "Message submitted successfully";
            }
            return "Message submission failed";
        } catch (SQLException e) {
            // Print the real cause on the server console, but only a generic message to the client
            System.out.println("Database error while saving message: " + e.getMessage());
            return "Message submission failed";
        } catch (RuntimeException e) {
            // e.g. the JDBC driver is missing or a runtime error occurred
            System.out.println("Unexpected error while saving message: " + e);
            return "Message submission failed";
        }
    }
}
