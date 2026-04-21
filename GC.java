import java.io.*;
import java.net.*;
import java.util.Scanner;

public class GC {
    public static void main(String args[]) {
        try (Scanner sc = new Scanner(System.in);
                Socket socket = new Socket("localhost", 5000)) {
            System.out.print("Enter your name: ");
            String name = sc.nextLine();

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            out.println(name);

            new Thread(() -> {
                try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }).start();

            String message;
            while (true) {
                message = sc.nextLine();
                if (message.equalsIgnoreCase("exit")) {
                    out.println("exit");
                    break;
                }
                out.println(message);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
