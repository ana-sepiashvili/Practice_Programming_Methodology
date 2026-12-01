import acm.program.ConsoleProgram;

import java.util.Arrays;

public class Problem55 extends ConsoleProgram {
    public void run() {
        int n = readInt("Enter n: ");
        int[] array = new int[n];
        int[] sorted = new int[n];
        for (int i = 0; i < n; i++) {
            int x = readInt(" enter number: ");
            array[i] = x;
            sorted[i] = x;
        }
        Arrays.sort(sorted);
        if (Arrays.equals(sorted, array)) {
            println("Sorted");
        } else {
            println("Not sorted");
        }
    }
}
