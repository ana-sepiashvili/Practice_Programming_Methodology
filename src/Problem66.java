import acm.program.ConsoleProgram;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class Problem66 extends ConsoleProgram {
    public void run() {
        setFont("-20");
        HashMap<String, Set<String>> map = new HashMap<>();
        inputFriends(map);
        findPeopleWithNoCommonFriends(map);
    }

    private void findPeopleWithNoCommonFriends(HashMap<String, Set<String>> map) {
        ArrayList<String> friends = new ArrayList<>(map.keySet());
        for (int i = 0; i < friends.size() - 1; i++) {
            for (int j = i + 1; j < friends.size(); j++) {
                if (!haveCommon(map.get(friends.get(i)), map.get(friends.get(j)))) {
                    println(friends.get(i) + " " + friends.get(j));
                    return;
                }
            }
        }
        println("Everyone has common friends!");
    }

    private boolean haveCommon(Set<String> friends1, Set<String> friends2) {
        for (String friend1 : friends1) {
           if (friends2.contains(friend1)) {
               return true;
           }
        }
        return false;
    }

    private void inputFriends(HashMap<String, Set<String>> map) {
        while (true) {
            String a = readLine("Enter first name: ");
            if (a.isEmpty()) break;

            String b = readLine("Enter second name: ");
            if (b.isEmpty()) break;

            if (map.containsKey(a)) { // already in map
                Set<String> set = map.get(a);
                set.add(b);
                map.put(a, set);
            } else { // first time
                Set<String> set = new HashSet<>();
                set.add(b);
                map.put(a, set);
            }
        }
    }
}