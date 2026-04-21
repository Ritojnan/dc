import java.util.*;

public class Berk {

    static final int DAY = 24 * 3600;

    public static int totaltime(int h, int m, int s) {
        return h * 3600 + m * 60 + s;
    }

    public static int[] time_convert(int seconds) {
        seconds = normalize(seconds);
        return new int[]{
                seconds / 3600,
                (seconds % 3600) / 60,
                seconds % 60
        };
    }

    public static int normalize(int seconds) {
        seconds = seconds % DAY;
        if (seconds < 0) seconds += DAY;
        return seconds;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        // Server time input
        System.out.println("Server Time:");
        System.out.print("Hour: ");
        int mh = sc.nextInt();
        System.out.print("Minutes: ");
        int mm = sc.nextInt();
        System.out.print("Seconds: ");
        int ms = sc.nextInt();

        int server_time = totaltime(mh, mm, ms);

        // Clients input
        System.out.println("----");
        System.out.print("Enter number of clients: ");
        int n = sc.nextInt();

        int client[][] = new int[n][3];

        for (int i = 0; i < n; i++) {
            System.out.println("----");
            System.out.println("Client C[" + i + "] Time:");
            System.out.print("Hour: ");
            client[i][0] = sc.nextInt();
            System.out.print("Minutes: ");
            client[i][1] = sc.nextInt();
            System.out.print("Seconds: ");
            client[i][2] = sc.nextInt();
        }

        int offset[] = new int[n];
        int avg_offset = 0;

        // Calculate offsets with wrap-around handling
        for (int i = 0; i < n; i++) {
            int client_time = totaltime(client[i][0], client[i][1], client[i][2]);

            int diff = client_time - server_time;

            // Wrap-around correction
            if (diff > DAY / 2) {
                diff -= DAY;
            } else if (diff < -DAY / 2) {
                diff += DAY;
            }

            offset[i] = diff;

            System.out.println("Client C[" + i + "] offset: " + offset[i] + " sec");

            avg_offset += offset[i];
        }

        // Include server offset = 0
        avg_offset = avg_offset / (n + 1);

        // Adjust server
        int new_server_time = normalize(server_time + avg_offset);
        int[] st = time_convert(new_server_time);

        System.out.println("\nAdjusted Server Time:");
        System.out.println(st[0] + " hr " + st[1] + " min " + st[2] + " sec");

        // Adjust clients
        for (int i = 0; i < n; i++) {
            int adjustment = avg_offset - offset[i];

            int client_time = totaltime(client[i][0], client[i][1], client[i][2]);
            int new_client_time = normalize(client_time + adjustment);

            int[] t = time_convert(new_client_time);

            System.out.println("Adjusted Client C[" + i + "] Time: "
                    + t[0] + " hr " + t[1] + " min " + t[2] + " sec");
        }

        sc.close();
    }
}