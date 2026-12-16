import acm.program.ConsoleProgram;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Problem64 extends ConsoleProgram {
    public void run() {
        setFont("-20");
        HashMap<String, ArrayList<String>> map = new HashMap<>();
        inputFriends(map);
        printFriendsNames(map);
    }

    private void printFriendsNames(HashMap<String, ArrayList<String>> map) {
        for (Map.Entry<String, ArrayList<String>> entry : map.entrySet()) {
           print(entry.getKey() + ": ");
           for (String name : entry.getValue()) { // entry.getValue() = ArrayList<String>
               print(name + ", ");
           }
           println();
        }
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