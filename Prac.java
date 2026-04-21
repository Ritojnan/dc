import java.util.*;

public class Prac {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int processes = 5;
        int resources = 3;

        int allocation[][] = {
                { 0, 1, 0 },
                { 2, 0, 0 },
                { 3, 0, 2 },
                { 2, 1, 1 },
                { 0, 0, 2 }
        };

        int max[][] = {
                { 7, 5, 3 },
                { 3, 2, 2 },
                { 9, 0, 2 },
                { 2, 2, 2 },
                { 4, 3, 3 }
        };

        int available[] = { 3, 3, 2 };

        int need[][] = new int[processes][resources];

        for (int i = 0; i < processes; i++) {
            for (int j = 0; j < resources; j++) {
                need[i][j] = max[i][j] - allocation[i][j];
            }

        }

        int safeSeq[] = new int[processes];
        boolean finished[] = new boolean[processes];
        int count = 0;

        while (count < processes) {

            boolean found = false;

            for (int i = 0; i < processes; i++) {
                if (!finished[i]) {
                    int j;
                    for (j = 0; j < resources; j++) {
                        if (need[i][j] > available[j]) {
                            break;
                        }
                    }

                    if (j == resources) {
                        for (int k = 0; k < resources; k++) {
                            available[k] += allocation[i][k];
                        }

                        safeSeq[count++] = i;
                        finished[i] = true;
                        found = true;

                    }
                }
            }

            if (!found) {
                System.out.println("System is Unsafe");
                return;
            }

        }

        System.out.print("Safe Sequence: ");
        for (int i = 0; i < processes; i++) {
            System.out.print("P" + safeSeq[i] + " ");
        }

        sc.close();
    }
}