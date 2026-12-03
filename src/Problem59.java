import acm.program.ConsoleProgram;

public class Problem59 extends ConsoleProgram {
    public void run() {
    }

    private int biggestRectangleSize(int[][] matrix) {
        int maxSize = 0;
        int n = matrix.length;
        int m = matrix[0].length;
        for (int rowStart = 0; rowStart < n; rowStart++) {
            for (int columnStart = 0; columnStart < m; columnStart++) {
                if (matrix[rowStart][columnStart] == 0) {
                    continue;
                }
                for (int rowEnd = rowStart; rowEnd < n; rowEnd++) {
                    for (int columnEnd = columnStart; columnEnd < m; columnEnd++) {
                        if (isValidRectangle(matrix, rowStart, columnStart, rowEnd, columnEnd)) {
                            int currSize = (rowEnd - rowStart + 1) * (columnEnd - columnStart + 1);
                            if (currSize > maxSize) {
                                maxSize = currSize;
                            }
                        }
                    }
                }
            }
        }
        return maxSize;
    }

    private boolean isValidRectangle(int[][] matrix, int rowStart, int columnStart, int rowEnd, int columnEnd) {
        for (int i = rowStart; i <= rowEnd; i++) {
            for (int j = columnStart; j <= columnEnd; j++) {
                if (matrix[i][j] == 0) {
                    return false;
                }
            }
        }
        return true;
    }
}
