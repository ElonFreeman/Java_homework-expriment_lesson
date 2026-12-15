import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * Remote Math Calculator - Server side
 *
 * Protocol (one request/response per line, UTF-8):
 *   Request : "number operator number"      e.g. 15 * 4
 *   Success : "OK:result"                   e.g. OK:60.0
 *   Failure : "ERROR:reason"                e.g. ERROR: Division by zero
 */
public class CalculatorServer {

    private static final int PORT = 8888;

    public static void main(String[] args) throws IOException {
        // [1] Create a ServerSocket and listen on the given port
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Calculator server started, listening on port " + PORT + " ...");
            while (true) {
                // Wait for a client connection (blocking call)
                Socket socket = serverSocket.accept();
                System.out.println("Client connected: " + socket.getRemoteSocketAddress());
                // Handle each connection in its own thread so one client cannot block others
                new Thread(() -> handleClient(socket)).start();
            }
        }
    }

    /** Handle all requests from one client connection */
    private static void handleClient(Socket socket) {
        try (Socket s = socket;
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(s.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter out = new PrintWriter(
                     new OutputStreamWriter(s.getOutputStream(), StandardCharsets.UTF_8), true)) {

            String line;
            while ((line = in.readLine()) != null) {   // null means the client has disconnected
                String response = process(line.trim());
                System.out.println("Received: \"" + line + "\"  ->  Response: \"" + response + "\"");
                out.println(response);
            }
        } catch (IOException e) {
            // An error on a single client must not stop the server
            System.out.println("Communication error with client: " + e.getMessage());
        }
    }

    /** Parse the expression and compute it; every error case is returned as an ERROR string */
    private static String process(String expr) {
        if (expr.isEmpty()) {
            return "ERROR: Input cannot be empty";
        }

        // Split on whitespace; must be exactly 3 tokens: operand1, operator, operand2
        String[] parts = expr.split("\\s+");
        if (parts.length != 3) {
            return "ERROR: Invalid input format, expected \"number operator number\", e.g. 15 * 4";
        }

        double a, b;
        try {
            a = Double.parseDouble(parts[0]);
            b = Double.parseDouble(parts[2]);
        } catch (NumberFormatException e) {
            return "ERROR: Invalid number format, operands must be valid numbers";
        }
        if (Double.isNaN(a) || Double.isInfinite(a) || Double.isNaN(b) || Double.isInfinite(b)) {
            return "ERROR: Invalid number format, operands must be finite numbers";
        }

        String op = parts[1];
        if (op.length() != 1) {
            return "ERROR: Unsupported operator: " + op;
        }

        switch (op.charAt(0)) {
            case '+':
                return "OK:" + (a + b);
            case '-':
                return "OK:" + (a - b);
            case '*':
                return "OK:" + (a * b);
            case '/':
                if (b == 0) {
                    return "ERROR: Division by zero";
                }
                return "OK:" + (a / b);
            default:
                return "ERROR: Unsupported operator: " + op + " (only + - * / are supported)";
        }
    }
}
