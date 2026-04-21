import java.io.*;
import java.net.*;

public class Exp1Server {
    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(5000);
        System.out.println("Server running...");

        while (true) {
            Socket s = server.accept();
            new Thread(() -> handle(s)).start();
        }
    }

    static void handle(Socket s) {
        try (
                BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {
            String msg;
            while ((msg = in.readLine()) != null) {
                if (msg.equalsIgnoreCase("exit")) {
                    out.println("Goodbye");
                    break;
                }
                out.println("Server: " + msg);
            }
            s.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}