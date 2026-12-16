import acm.program.ConsoleProgram;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Problem65 extends ConsoleProgram {
    public void run() {
        setFont("-20");
        HashMap<String, ArrayList<String>> map = new HashMap<>();
        inputFriends(map);
        findPersonWithMaxFriends(map);
    }

    private void findPersonWithMaxFriends(HashMap<String, ArrayList<String>> map) {
        int max = 0;
        String name = "";
        for (Map.Entry<String, ArrayList<String>> entry : map.entrySet()) {
            if (entry.getValue().size() > max) {
                max = entry.getValue().size();
                name = entry.getKey();
            }
        }
        println("Person with max friends is " + name);
        println("With " + max + " friends");
    }

    private void inputFriends(HashMap<String, ArrayList<String>> map) {
        while (true) {
            String a = readLine("Enter first name: ");
            if (a.isEmpty()) break;

            String b = readLine("Enter second name: ");
            if (b.isEmpty()) break;

            if (map.containsKey(a)) { // already in map
                ArrayList<String> list = map.get(a);
                list.add(b);
                map.put(a, list);
            } else { // first time
                ArrayList<String> list = new ArrayList<>();
                list.add(b);
                map.put(a, list);
            }
        }
    }
}