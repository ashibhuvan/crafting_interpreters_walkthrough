import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Lox {
    public static void main(String[] args) {

        if (args.length > 1) {
            System.out.println("Can only have 1 arg, the script path");
            System.exit(64);
        }

        if (args.length == 1)
            runFile(args[0]);
        else runPrompt();

    }


    private static void runFile(String path) {
        byte[] bytes = File.readAllBytes(Paths.get(path));
        run(new String(bytes, Charset.defaultCharset()));
    }

    private static void runPrompt() throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        
        for (;;) {
            System.out.print("> ");
            String line = reader.readLine();

            if (line == null) break;

            run(line);
        }
    }

}
