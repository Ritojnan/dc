import java.util.*;

class Node extends Thread {
    int id;
    double value;
    List<Node> neighbors;

    public Node(int id, double value) {
        this.id = id;
        this.value = value;
        this.neighbors = new ArrayList<>();
    }

    public void addNeighbor(Node n) {
        neighbors.add(n);
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 10; i++) { // iterations
                double sum = value;

                System.out.print("Iteration " + i + " | Node " + id + " reads: " + value);

                for (Node n : neighbors) {
                    sum += n.value;
                    System.out.print(", " + n.value);
                }

                double newValue = sum / (neighbors.size() + 1);

                System.out.println(" -> new value = " + newValue);

                value = newValue;

                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

public class DistributedAveraging {
    public static void main(String[] args) throws Exception {

        Node n1 = new Node(1, 10);
        Node n2 = new Node(2, 20);
        Node n3 = new Node(3, 30);
        Node n4 = new Node(4, 40);

        Node[] nodes = {n1, n2, n3, n4};

        // Fully connected network
        for (Node n : nodes) {
            for (Node m : nodes) {
                if (n != m) n.addNeighbor(m);
            }
        }

        // Start threads
        for (Node n : nodes) n.start();

        // Wait for completion
        for (Node n : nodes) n.join();

        System.out.println("\nFinal Values:");
        for (Node n : nodes) {
            System.out.println("Node " + n.id + " = " + n.value);
        }
    }
}