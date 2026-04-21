class RicartAgrawala {

    static int n = 3;
    static int[] timestamp = {5, 3, 7}; // example timestamps

    static void requestCS(int p) {

        System.out.println("Process " + p + " requests Critical Section");

        for (int i = 0; i < n; i++) {
            if (i == p) continue;

            System.out.println("P" + p + " sends REQUEST to P" + i);

            if (timestamp[p] < timestamp[i]) {
                System.out.println("P" + i + " sends OK to P" + p);
            } else {
                System.out.println("P" + i + " defers reply to P" + p);
            }
        }

        System.out.println("Process " + p + " enters Critical Section\n");
    }

    public static void main(String[] args) {

        requestCS(1); // Process 1 wants CS
    }
}