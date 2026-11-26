import acm.program.ConsoleProgram;

import java.util.Arrays;

public class Problem54 extends ConsoleProgram {
    public void run() {
        int n = readInt("Enter n: ");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = readInt("Enter number: ");
        }
        Arrays.sort(arr);
        println("Larget number is: " + arr[n - 1]);
        println("Second larget number is: " + arr[n - 2]);
    }
}
