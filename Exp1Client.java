import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Exp1Client {
    public static void main(String[] args) {
        String hostname = "127.0.0.1"; // Localhost
        int port = 5000;

        try (Socket socket = new Socket(hostname, port); Scanner scanner = new Scanner(System.in);) {
            System.out.println("Connected to server...");

            OutputStream output = socket.getOutputStream();
            PrintWriter writer = new PrintWriter(output, true);

            InputStream input = socket.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(input));

            String text;

            do {
                System.out.print("Enter msg for server: ");
                text = scanner.nextLine();

                writer.println(text); // Send to server

                String response = reader.readLine(); // Receive from server
                System.out.println(response);

            } while (!text.equalsIgnoreCase("exit"));
            // } catch (Exception e) {
            // System.err.println("Server not found: " + e.getMessage());
            // }
        } catch (UnknownHostException e) {
            System.err.println("Server not found: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("I/O error: " + e.getMessage());
        }
    }
}