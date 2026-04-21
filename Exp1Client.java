import java.io.*;
import java.net.*;
import java.util.*;

public class Exp1Client {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("127.0.0.1", 5000);
        System.out.println("Connected");

        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        Scanner sc = new Scanner(System.in);

        String msg;
        while (true) {
            System.out.print("Enter: ");
            msg = sc.nextLine();
            out.println(msg);

            System.out.println(in.readLine());
            if (msg.equalsIgnoreCase("exit"))
                break;
        }

        s.close();
    }
}