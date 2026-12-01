import acm.program.ConsoleProgram;

public class Problem58 extends ConsoleProgram {
    public void run() {

    }

    private boolean isMagicMatrix(int[][] matrix) {
        if (matrix.length != matrix[0].length) {
            return false;
        }
        int n = matrix.length;
        int[] frequency = new int[n * n + 1];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int number = matrix[i][j];
                if (number < 1 || number > n * n || frequency[number] == 1) {
                    return false;
                }
                frequency[number] = 1;
            }
        }

        return true;
    }
}
