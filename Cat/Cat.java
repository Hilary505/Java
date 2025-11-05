import java.io.*;

public class Cat {
   public static void cat(String[] args) throws IOException {
    if (args.length == 0) {
        return;
    }
    String fileName = args[0];
    try(FileInputStream inputStream = new FileInputStream(fileName)) {
        byte[] buffer = new byte[1024];
        int bytesRead;

        while ((bytesRead = inputStream.read(buffer)) !=-1){
            System.out.write(buffer, 0, bytesRead);
        }
    }
}
}