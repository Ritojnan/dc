import java.io.*;
import java.net.*;
import java.util.Scanner;

public class GroupChatClient {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 5000); Scanner scanner = new Scanner(System.in);) {
            System.out.print("Enter your name: ");

            String name = scanner.nextLine();

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            out.println(name); // Send name to server first

            // Thread to listen for messages from server
            new Thread(() -> {
                try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
                    String serverMsg;
                    while ((serverMsg = in.readLine()) != null) {
                        System.out.println("\n" + serverMsg);
                        System.out.print("> "); // Prompt for user
                    }
                } catch (IOException e) {
                    System.out.println("Connection to server lost.");
                }
            }).start();

            // Main thread handles sending messages
            String message;
            while (true) {
                message = scanner.nextLine();
                if (message.equalsIgnoreCase("exit")) {
                    out.println("exit");
                    break;
                }
                out.println(message);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}