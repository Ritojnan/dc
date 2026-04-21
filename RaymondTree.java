import java.util.*;

class Node {
    int id;
    int holder; // ID of the neighbor toward the token
    Queue<Integer> requestQueue = new LinkedList<>();
    boolean hasToken = false;

    public Node(int id, int holder) {
        this.id = id;
        this.holder = holder;
    }
}

public class RaymondTree {
    static Node[] nodes;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Define a tree structure based on the provided adjacency matrix logic
        // For 5 nodes, Node 0 is root/token holder initially.
        nodes = new Node[5];
        nodes[0] = new Node(0, 0); // Root points to itself
        nodes[0].hasToken = true;

        nodes[1] = new Node(1, 0); // Children of 0
        nodes[2] = new Node(2, 0);
        nodes[3] = new Node(3, 1); // Children of 1
        nodes[4] = new Node(4, 1);

        System.out.println("Raymond's Tree-Based Mutual Exclusion");
        System.out.println("Initial Token Holder: Node 0");
        System.out.println("Tree Structure: 0 -> (1, 2), 1 -> (3, 4)");

        while (true) {
            System.out.print("\nEnter the process ID who wants to enter the CS (or -1 to exit): ");
            int requester = sc.nextInt();
            if (requester == -1)
                break;

            initiateRequest(requester);
        }
        sc.close();
    }

    static void initiateRequest(int id) {
        System.out.println("\n--- New Request from Process " + id + " ---");
        addToQueueAndForward(id, id);
    }

    static void addToQueueAndForward(int currentNode, int originalRequester) {
        Node node = nodes[currentNode];
        node.requestQueue.add(originalRequester);

        System.out.println("Process " + currentNode + " adding request to queue. Queue: " + node.requestQueue);

        if (node.hasToken) {
            System.out.println("Node " + currentNode + " has the token. Starting transfer...");
            transferToken(currentNode);
        } else {
            System.out.println("Process " + currentNode + " sending Request to parent (Holder) Process " + node.holder);
            addToQueueAndForward(node.holder, currentNode);
        }
    }

    static void transferToken(int currentNode) {
        Node node = nodes[currentNode];

        while (!node.requestQueue.isEmpty()) {
            int nextInLine = node.requestQueue.poll();

            if (nextInLine == currentNode) {
                System.out.println(">> Process " + currentNode + " enters the Critical Section <<");
                System.out.println("Request Queue of Process " + currentNode + " is empty. Releasing CS.");
            } else {
                // Transfer token to neighbor
                System.out.println("Node " + currentNode + " sends token to Node " + nextInLine);
                node.hasToken = false;
                node.holder = nextInLine;

                nodes[nextInLine].hasToken = true;
                nodes[nextInLine].holder = nextInLine; // New holder
                transferToken(nextInLine);
                return;
            }
        }
    }
}