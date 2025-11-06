import java.io.File;

public class FileSearch {
    public static String searchFile(String fileName) {
        File startDir = new File("documents");
        if(!startDir.exists() || !startDir.isDirectory()) {
            return "The 'documents' folder does not exist";
        }
        String foundPath = searchRecursive(startDir, fileName);

        return foundPath != null? foundPath : "File not found";
    }
    private static String searchRecursive(File directory, String fileName) {
        File[] files = directory.listFiles();
        if(files == null) return null;

        for (File file : files){
            if(file.isFile() && file.getName().equals(fileName)) {
                return file.getPath();
            }else if (file.isDirectory()){
                String result = searchRecursive(file, fileName);
                if (result != null){
                    return result;
                }
            }
        }
        return null;
    }
}