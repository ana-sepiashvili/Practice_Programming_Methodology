import acm.program.ConsoleProgram;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Problem52 extends ConsoleProgram {
    private static final String FILE_NAME = "src/Problem52.java";

    public void run() {
        setFont("-20");
        try (BufferedReader rd = new BufferedReader(new FileReader(FILE_NAME))) {
            while (true) {
                String line = rd.readLine();
                if (line == null) {
                    break;
                }
                println(line);
            }
        } catch (IOException e) {
            println(e.getMessage());
        }
    }
}
