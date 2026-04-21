import java.io.*;
import java.net.*;
import java.util.*;

public class ChatClient {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 5000);
        Scanner sc = new Scanner(System.in);

        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));

        System.out.print("Name: ");
        out.println(sc.nextLine());

        // listen thread
        new Thread(() -> {
            try {
                String msg;
                while ((msg = in.readLine()) != null)
                    System.out.println(msg);
            } catch (Exception ignored) {
            }
        }).start();

        // send messages
        while (true) {
            String msg = sc.nextLine();
            out.println(msg);
            if (msg.equalsIgnoreCase("exit"))
                break;
        }

        s.close();
    }
}