import java.util.Scanner;

public class BullyAlgorithm {
    private int n;
    private boolean[] state;
    private int coordinator;

    public BullyAlgorithm(int n) {
        this.n = n;
        this.state = new boolean[n];
        // Initially all processes are up
        for (int i = 0; i < n; i++) {
            state[i] = true;
        }
        coordinator = n - 1; // Highest ID is coordinator
    }

    public void crash(int id) {
        state[id] = false;
        System.out.println("Process " + id + " has crashed.");
    }

    public void initiateElection(int detectorId) {
        System.out.println("\nProcess " + detectorId + " detects Coordinator " + coordinator + " failure.");
        System.out.println("New Election started by Process " + detectorId + "...");
        elect(detectorId);
    }

    private void elect(int id) {
        boolean higherProcessFound = false;

        for (int i = id + 1; i < n; i++) {
            System.out.println("Election message sent from " + id + " to " + i);
            if (state[i]) {
                System.out.println("Okay message from " + i);
                higherProcessFound = true;
            }
        }

        if (higherProcessFound) {
            // Find the next highest active process to continue the election
            for (int i = id + 1; i < n; i++) {
                if (state[i]) {
                    elect(i);
                    return;
                }
            }
        } else {
            // No higher process responded; this process wins
            coordinator = id;
            System.out.println("\nFinal coordinator is " + coordinator);
            announceCoordinator();
        }
    }

    private void announceCoordinator() {
        for (int i = 0; i < n; i++) {
            if (i != coordinator) {
                System.out.println("Message to " + i + ": Coordinator is " + coordinator);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of processes: ");
        int n = sc.nextInt();

        BullyAlgorithm bully = new BullyAlgorithm(n);

        System.out.print("Enter process ID to crash (e.g., " + (n - 1) + "): ");
        int crashedId = sc.nextInt();
        bully.crash(crashedId);

        System.out.print("Enter process ID that detects the crash: ");
        int detectorId = sc.nextInt();

        bully.initiateElection(detectorId);
        
        sc.close();
    }
}