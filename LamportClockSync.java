import java.util.Scanner;

class Process {
    int id;
    int clock;

    public Process(int id, int initialTime) {
        this.id = id;
        this.clock = initialTime;
    }

    // Rule 1: Increment before sending
    public int send() {
        clock++;
        System.out.println("Process " + id + " sent a packet at logical time " + clock);
        return clock; // Return timestamp to be attached to the message
    }

    // Rule 2: Update on receipt
    public void receive(int senderTimestamp) {
        clock = Math.max(clock, senderTimestamp) + 1;
        System.out.println("Process " + id + " received a packet. Updated clock to " + clock);
    }
}

public class LamportClockSync {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Initialize Clocks
        Process p1 = new Process(1, 0);
        Process p2 = new Process(2, 5);

        System.out.println("Process 1 initial time: " + p1.clock);
        System.out.println("Process 2 initial time: " + p2.clock);
        System.out.println("------------------------------------");

        while (true) {
            System.out.print("\nChoose sender (1 or 2) or type 'exit': ");
            String input = sc.next();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            if (input.equals("1")) {
                // Process 1 sends to Process 2
                int timestamp = p1.send();
                p2.receive(timestamp);
            } else if (input.equals("2")) {
                // Process 2 sends to Process 1
                int timestamp = p2.send();
                p1.receive(timestamp);
            } else {
                System.out.println("Invalid input. Enter 1, 2, or exit.");
            }

            System.out.println("Current Status -> P1: " + p1.clock + " | P2: " + p2.clock);
        }

        System.out.println("Simulation ended.");
        sc.close();
    }
}