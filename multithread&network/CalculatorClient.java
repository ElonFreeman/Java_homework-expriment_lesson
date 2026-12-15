import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ConnectException;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Remote Math Calculator - Client side
 *
 * Reads an expression from the console (e.g. 15 * 4), sends it to the server,
 * and prints the returned result. Type exit or press Ctrl+D to quit.
 */
public class CalculatorClient {

    private static final String HOST = "localhost";
    private static final int PORT = 8888;

    public static void main(String[] args) {
        // [2] Connect to the server with a Socket
        try (Socket socket = new Socket(HOST, PORT);
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter out = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Connected to calculator server " + HOST + ":" + PORT);
            System.out.println("Enter an expression as: number operator number (e.g. 15 * 4). Type exit to quit.");

            while (true) {
                System.out.print("> ");
                if (!scanner.hasNextLine()) {
                    break;
                }
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                if (line.equalsIgnoreCase("exit")) {
                    break;
                }

                // Send the request
                out.println(line);

                // Read the server response
                String resp = in.readLine();
                if (resp == null) {
                    System.out.println("Server closed the connection");
                    break;
                }
                if (resp.startsWith("OK:")) {
                    System.out.println("Result: " + resp.substring(3));
                } else if (resp.startsWith("ERROR:")) {
                    System.out.println("Error: " + resp.substring("ERROR:".length()).trim());
                } else {
                    System.out.println("Unknown response: " + resp);
                }
            }
        } catch (ConnectException e) {
            System.out.println("Cannot connect to server, make sure it is running on " + HOST + ":" + PORT);
        } catch (IOException e) {
            System.out.println("Communication error: " + e.getMessage());
        }
        System.out.println("Client exited");
    }
}
