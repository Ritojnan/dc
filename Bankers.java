class Bankers {

    public static void main(String[] args) {

        int processes = 4;
        int resources = 3;

        int allocation[][] = {
                { 0, 1, 0 },
                { 2, 0, 0 },
                { 3, 0, 2 },
                { 0, 0, 1 }
        };

        int max[][] = {
                { 7, 5, 3 },
                { 3, 2, 2 },
                { 9, 0, 2 },
                { 2, 2, 2 }
        };

        int available[] = { 3, 3, 2 };

        int need[][] = new int[processes][resources];

        // Calculate Need
        for (int i = 0; i < processes; i++) {
            for (int j = 0; j < resources; j++) {
                need[i][j] = max[i][j] - allocation[i][j];
            }
        }

        boolean finished[] = new boolean[processes];
        int safeSeq[] = new int[processes];
        int work[] = available.clone();

        int count = 0;

        while (count < processes) {

            boolean found = false;

            for (int i = 0; i < processes; i++) {

                if (!finished[i]) {

                    int j;
                    for (j = 0; j < resources; j++) {
                        if (need[i][j] > work[j])
                            break;
                    }

                    if (j == resources) {

                        for (int k = 0; k < resources; k++) {
                            work[k] += allocation[i][k];
                        }

                        safeSeq[count++] = i;
                        finished[i] = true;
                        found = true;
                    }
                }
            }

            if (!found) {
                System.out.println("System is NOT in safe state");
                return;
            }
        }

        System.out.print("Safe Sequence: ");
        for (int i = 0; i < processes; i++) {
            System.out.print("P" + safeSeq[i] + " ");
        }
    }
}