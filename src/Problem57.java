import acm.program.ConsoleProgram;

import java.util.Arrays;

public class Problem57 extends ConsoleProgram {
    public void run() {
        String str1 = readLine("Enter word 1: ");
        String str2 = readLine("Enter word 2: ");
        println(isAnagram(str1, str2));
    }

    private boolean isAnagram(String str1, String str2) {
        if (str1.length() == str2.length()) {
            int[] symbols1 = new int[26];
            int[] symbols2 = new int[26];
            for (int i = 0; i < str1.length(); i++) {
                int index = str1.charAt(i) - 'a';
                symbols1[index] = symbols1[index] + 1;
                int index2 = str2.charAt(i) - 'a';
                symbols2[index2]++;
            }
            return Arrays.equals(symbols1, symbols2);
        } else {
            return false;
        }
    }
}
