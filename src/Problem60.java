import acm.program.ConsoleProgram;

import java.util.ArrayList;

public class Problem60 extends ConsoleProgram {
    public void run() {
        ArrayList<Integer> list = new ArrayList<>();
        int n = readInt("Enter number: ");
        while (n != -1) {
            list.add(n);
            n = readInt("Enter number: ");
        }
        for (int i = 0; i < list.size(); i++) {
            println(list.get(list.size() - i - 1));
        }
    }
}
