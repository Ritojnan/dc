import java.util.*;
public class LoadBalancing {


    static Map<Integer, Integer> nodes = new LinkedHashMap<>();
    static Scanner sc = new Scanner(System.in);


    public static void main(String[] args) {


        System.out.print("Enter the no. of nodes: ");
        int n = sc.nextInt();
        System.out.print("Enter the no. of processes: ");
        int p = sc.nextInt();
        for (int i = 0; i < n; i++) {
            nodes.put(i, 0);
        }


        for (int i = 0; i < p; i++) {
            addProcess(false);
        }
        displayNodes();
        while (true) {
            System.out.println("\nCurrent Load Distribution: " + nodes);


            System.out.println("\nPress 1 to add a process");
            System.out.println("Press 2 to remove a process");
            System.out.println("Press 3 to add a Node");
            System.out.println("Press 4 to remove a Node");
            System.out.println("Press 5 to exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {


                case 1:
                    addProcess(true);
                    break;


                case 2:
                    removeProcess();
                    break;


                case 3:
                    addNode();
                    break;


                case 4:
                    removeNode();
                    break;


                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
            displayNodes();
        }
    }


    static void addProcess(boolean showMessage) {


        int minNode = -1;
        int minLoad = Integer.MAX_VALUE;


        for (Map.Entry<Integer, Integer> entry : nodes.entrySet()) {
            if (entry.getValue() < minLoad) {
                minLoad = entry.getValue();
                minNode = entry.getKey();
            }
        }


        nodes.put(minNode, nodes.get(minNode) + 1);


        if (showMessage)
            System.out.println("Process added to Node " + minNode);
    }


    static void removeProcess() {


        int maxNode = -1;
        int maxLoad = -1;


        for (Map.Entry<Integer, Integer> entry : nodes.entrySet()) {
            if (entry.getValue() > maxLoad) {
                maxLoad = entry.getValue();
                maxNode = entry.getKey();
            }
        }


        if (maxLoad > 0) {
            nodes.put(maxNode, nodes.get(maxNode) - 1);
            System.out.println("Process removed from Node " + maxNode);
        } else {
            System.out.println("No processes to remove.");
        }
    }


    static void addNode() {


        int newNodeId = Collections.max(nodes.keySet()) + 1;
        nodes.put(newNodeId, 0);


        System.out.println("New Node " + newNodeId + " added");
        System.out.println("Rebalancing processes...");
        balanceLoad();
    }

    static void balanceLoad() {
        while (true) {
            int maxNode = -1, minNode = -1;
            int maxLoad = -1, minLoad = Integer.MAX_VALUE;

            for (Map.Entry<Integer, Integer> entry : nodes.entrySet()) {
                if (entry.getValue() > maxLoad) {
                    maxLoad = entry.getValue();
                    maxNode = entry.getKey();
                }
                if (entry.getValue() < minLoad) {
                    minLoad = entry.getValue();
                    minNode = entry.getKey();
                }
            }

            if (maxLoad - minLoad <= 1) {
                break;
            }

            nodes.put(maxNode, maxLoad - 1);
            nodes.put(minNode, minLoad + 1);
        }
    }


    static void removeNode() {


        System.out.print("Enter node ID to remove: ");
        int nodeId = sc.nextInt();


        if (!nodes.containsKey(nodeId)) {
            System.out.println("Node does not exist!");
            return;
        }
        int processes = nodes.get(nodeId);
        nodes.remove(nodeId);
        System.out.println("Node " + nodeId + " removed");
        System.out.println("Redistributing " + processes + "processes...");
        for (int i = 0; i < processes; i++) {
            addProcess(false);
        }
    }
    static void displayNodes() {
        System.out.println("\nNode Status:");
        for (Map.Entry<Integer, Integer> entry : nodes.entrySet()) {
         System.out.println("Node " + entry.getKey() + " has " + entry.getValue() + " Processes");
        }
    }
}
