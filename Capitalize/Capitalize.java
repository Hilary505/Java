import java.io.*;

public class Capitalize {
    public static void capitalize(String[] args) throws IOException {
        if (args.length < 2) return;

        try (Reader reader = new FileReader(args[0]);
             Writer writer = new FileWriter(args[1])) {

            int c;
            while ((c = reader.read()) != -1) {
                if (Character.isLetter(c)) {
                    writer.write(Character.toUpperCase(c));
                } else {
                    writer.write(c);
                }
            }
        }
    }
}
