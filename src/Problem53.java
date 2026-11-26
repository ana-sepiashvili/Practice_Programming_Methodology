import acm.program.ConsoleProgram;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Problem53 extends ConsoleProgram {
    private static final String FILE_NAME = "src/Problem53.java";

    public void run() {
        int numSymbols = 0;
        int numWords = 0;
        int numSentences = 0;
        int numDots = 0;
        int numQuestionMarks = 0;
        int numExclamationMarks = 0;

        try (BufferedReader rd = new BufferedReader(new FileReader(FILE_NAME))) {
            while (true) {
                String line = rd.readLine();
                if (line == null) {
                    break;
                }
                numSymbols += line.length();

                StringTokenizer tokenizer = new StringTokenizer(line);
                numWords += tokenizer.countTokens();

                for (int i = 0; i < line.length(); i++) {
                    if (line.charAt(i) == '.') {
                        numSentences++;
                        numDots++;
                    } else if (line.charAt(i) == '?') {
                        numSentences++;
                        numQuestionMarks++;
                    } else if (line.charAt(i) == '!') {
                        numSentences++;
                        numExclamationMarks++;
                    }
                }
            }
        } catch (IOException e) {
            println(e.getMessage());
            return;
        }
        println("symbols: " + numSymbols);
        println("words: " + numWords);
        println("sentences: " + numSentences);
        println("ends with .: " + numDots);
        println("ends with ?: " + numQuestionMarks);
        println("ends with !: " + numExclamationMarks);
    }
}
