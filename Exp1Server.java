import java.io.*;
import java.net.*;

public class Exp1Server {
    public static void main(String[] args) {
        int port = 5000; // Server port

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server is running and listening on port " + port + "...");

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("New client connected: " + socket.getInetAddress());

                // Create a new thread for each client
                new ClientHandler(socket).start();
            }
        } catch (IOException e) {
            System.err.println("Server exception: " + e.getMessage());
        }
    }
}

class ClientHandler extends Thread {
    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        try (
                InputStream input = socket.getInputStream();
                BufferedReader reader = new BufferedReader(new InputStreamReader(input));
                OutputStream output = socket.getOutputStream();
                PrintWriter writer = new PrintWriter(output, true)) {
            String clientMessage;

            while ((clientMessage = reader.readLine()) != null) {
                System.out.println("Received request: " + clientMessage);

                if ("exit".equalsIgnoreCase(clientMessage)) {
                    writer.println("Server: Goodbye!");
                    break;
                }

                // Simple Logic: Respond to the client
                String response = "Server: " + clientMessage + " (Processed successfully)";
                writer.println(response);
            }

            socket.close();
        } catch (IOException e) {
            System.err.println("Handler exception: " + e.getMessage());
        }
    }
}