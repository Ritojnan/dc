import java.util.*;

public class LB{
    static Map<Integer,Integer> nodes = new LinkedHashMap<>();
    static Scanner sc =  new Scanner(System.in);

    public static void main(String[] args){
        System.out.print("Enter the no. of nodes: ");
        int n = sc.nextInt();
        System.out.print("Enter the no. of processes: ");
        int p = sc.nextInt();

        for (int i=0;i<n;i++){
            nodes.put(i,0);
        }

        for (int i=0;i<n;i++){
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

    static void addProcess(boolean showMessage){
        int minNode=-1;
        int minLoad=Integer.MAX_VALUE;

        for (Map.Entry<Integer,Integer> entry:nodes.entrySet()){
            if (entry.getValue()<minLoad){
                minNode=entry.getValue();
                minLoad=entry.getKey();
            }
        }

        nodes.put(minNode,nodes.get(minNode)+1);

        if (showMessage)
            System.out.println("Process added to Node " + minNode);

    }

    static void removeProcess(){
        int maxNode=-1;
        int maxLoad=Integer.MIN_VALUE;

        for (Map.Entry<Integer,Integer> entry:nodes.entrySet()){
            if (entry.getValue()>maxLoad){
                maxNode=entry.getValue();
                maxLoad=entry.getKey();
            }
        }

        nodes.put(maxNode,nodes.get(maxNode)-1);

    }

    static void addNode(){

    }

    
    static void removeNode(){

    }

    static void displayNodes() {
        System.out.println("\nNode Status:");
        for (Map.Entry<Integer, Integer> entry : nodes.entrySet()) {
         System.out.println("Node " + entry.getKey() + " has " + entry.getValue() + " Processes");
        }
    }

}