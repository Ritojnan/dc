import java.util.*;
import java.util.concurrent.*;

class Process implements Runnable {
    int id;
    int totalProcesses;
    volatile int clock = 0;
    volatile boolean requestingCS = false;
    int requestTimestamp;

    Set<Integer> repliesReceived = ConcurrentHashMap.newKeySet();
    Queue<Integer> deferred = new ConcurrentLinkedQueue<>();

    static List<Process> processes = new ArrayList<>();

    public Process(int id, int total) {
        this.id = id;
        this.totalProcesses = total;
    }

    void sendRequest() {
        requestingCS = true;
        clock++;
        requestTimestamp = clock;
        repliesReceived.clear();

        System.out.println("Process " + id + " requesting CS at time " + requestTimestamp);

        for (Process p : processes) {
            if (p.id != this.id) {
                p.receiveRequest(this.id, requestTimestamp);
            }
        }
    }

    synchronized void receiveRequest(int fromId, int timestamp) {
        clock = Math.max(clock, timestamp) + 1;

        boolean defer = requestingCS &&
                ((requestTimestamp < timestamp) ||
                        (requestTimestamp == timestamp && id < fromId));

        if (defer) {
            deferred.add(fromId);
        } else {
            sendReply(fromId);
        }
    }

    void sendReply(int toId) {
        for (Process p : processes) {
            if (p.id == toId) {
                p.receiveReply(this.id);
            }
        }
    }

    void receiveReply(int fromId) {
        repliesReceived.add(fromId);
    }

    void enterCS() {
        System.out.println("Process " + id + " ENTERING CS");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException ignored) {
        }
        System.out.println("Process " + id + " EXITING CS");
    }

    void releaseCS() {
        requestingCS = false;

        while (!deferred.isEmpty()) {
            int pid = deferred.poll();
            sendReply(pid);
        }
    }

    @Override
    public void run() {
        try {
            Thread.sleep(new Random().nextInt(2000));

            sendRequest();

            while (repliesReceived.size() < totalProcesses - 1) {
                Thread.sleep(100);
            }

            enterCS();
            releaseCS();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

public class RicartAgrawalaSimulation {
    public static void main(String[] args) throws InterruptedException {
        int n = 3;

        for (int i = 0; i < n; i++) {
            Process p = new Process(i, n);
            Process.processes.add(p);
        }

        ExecutorService executor = Executors.newFixedThreadPool(n);

        for (Process p : Process.processes) {
            executor.execute(p);
        }

        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);
    }
}