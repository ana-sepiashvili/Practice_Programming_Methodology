import acm.program.ConsoleProgram;

import java.util.HashMap;

public class Problem62 extends ConsoleProgram {
    public void run() {
        HashMap<String, Integer> map = new HashMap<>();
        inputNames(map);
        findPersonWithMaxInputs(map);
    }

    private void findPersonWithMaxInputs(HashMap<String, Integer> map) {
        int max = 0;
        String maxName = "";
        for (String name : map.keySet()) {
            if (map.get(name) > max) {
                max = map.get(name);
                maxName = name;
            }
        }
        println(maxName + ": " + max);
    }

    private void inputNames(HashMap<String, Integer> map) {
        while (true) {
            String name = readLine("Enter name: ");
            if (name.isEmpty()) break;
            if (map.containsKey(name)) {
                map.put(name, map.get(name) + 1);
            } else  {
                map.put(name, 1);
            }
        }
    }
}
