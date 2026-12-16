import acm.program.ConsoleProgram;

import java.util.HashMap;
import java.util.Map;

public class Problem63 extends ConsoleProgram {
    public void run() {
        HashMap<String, Integer> map = new HashMap<>();
        inputFriends(map);
        findPersonWithMaxFriends(map);
    }

    private void findPersonWithMaxFriends(HashMap<String, Integer> map) {
        int max = 0;
        String name = "";
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                name = entry.getKey();
            }
        }
        println("Person with max friends is " + name);
        println("With " + max + " friends");
    }

    private void inputFriends(HashMap<String, Integer> map) {
        while (true) {
            String a = readLine("Enter first name: ");
            if (a.isEmpty()) break;

            String b = readLine("Enter second name: ");
            if (b.isEmpty()) break;

            if (map.containsKey(a)) {
                map.put(a, map.get(a) + 1);
            } else {
                map.put(a, 1);
            }
        }
    }
}
