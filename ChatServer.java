import java.io.*;
import java.net.*;
import java.util.*;

public class ChatServer {
    static List<PrintWriter> clients = Collections.synchronizedList(new ArrayList<>());

    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(5000);
        System.out.println("Server started...");

        while (true) {
            Socket s = server.accept();
            new Thread(() -> handle(s)).start();
        }
    }

    static void handle(Socket s) {
        try (
                BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {
            clients.add(out);
            String name = in.readLine();
            broadcast(name + " joined");

            String msg;
            while ((msg = in.readLine()) != null && !msg.equalsIgnoreCase("exit")) {
                broadcast(name + ": " + msg);
            }

            broadcast(name + " left");
            clients.remove(out);
            s.close();

        } catch (Exception ignored) {
        }
    }

    static void broadcast(String msg) {
        synchronized (clients) {
            for (PrintWriter c : clients)
                c.println(msg);
        }
    }
}