import acm.program.ConsoleProgram;

public class Problem61 extends ConsoleProgram {
    public void run() {
        int m = readInt("Enter number m: ");
        int n = readInt("Enter number n: ");
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = readInt("Enter a number: ");
        }
        for (int l = 0; l < n - 1; l++) {
            for (int r = l + 1; r < n; r++) {
                if (array[l] + array[r] == m) {
                    println("one number is " + array[l]);
                    println("other one is " + array[r]);
                    return;
                }
            }
        }
        println("No such numbers");
    }
}
