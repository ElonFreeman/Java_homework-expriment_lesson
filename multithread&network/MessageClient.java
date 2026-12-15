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
 * Student Message Submission System - Client side
 *
 * Reads the student name and message content from the console, sends them to the
 * server (one line each) and prints the response returned by the server.
 * Enter exit as the student name (or press Ctrl+D) to quit.
 */
public class MessageClient {

    private static final String HOST = "localhost";
    private static final int PORT = 9000;

    public static void main(String[] args) {
        try (Socket socket = new Socket(HOST, PORT);
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter out = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Connected to message server " + HOST + ":" + PORT);
            System.out.println("Enter exit as the student name to quit.");

            while (true) {
                System.out.print("Student name: ");
                if (!scanner.hasNextLine()) {
                    break;
                }
                String name = scanner.nextLine();
                if (name.trim().equalsIgnoreCase("exit")) {
                    break;
                }

                System.out.print("Message content: ");
                if (!scanner.hasNextLine()) {
                    break;
                }
                String content = scanner.nextLine();

                // Send the request: line 1 = name, line 2 = content
                out.println(name);
                out.println(content);

                // Read and display the server response
                String response = in.readLine();
                if (response == null) {
                    System.out.println("Server closed the connection");
                    break;
                }
                System.out.println("Server: " + response);
                System.out.println();
            }
        } catch (ConnectException e) {
            System.out.println("Cannot connect to server, make sure MessageServer is running on "
                    + HOST + ":" + PORT);
        } catch (IOException e) {
            System.out.println("Communication error: " + e.getMessage());
        }
        System.out.println("Client exited");
    }
}
