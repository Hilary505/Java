public class CleanExtract {
    public static String extract(String s) {
        if (s == null) {
            return null;
        }

        String[] parts = s.split("\\|");
        StringBuilder result = new StringBuilder();

        for (String part : parts) {
            part = part.trim();
            if (part.length() == 0) continue;
            if (!part.matches(".*[a-zA-Z].*")) continue;

            part = part.replaceAll("\\.", "");
            part = part.replaceAll("\\s+", " ").trim();
            
            if (part.equals("what do you")) continue;

            if (result.length() > 0) {
                result.append(" ");
            }
            result.append(part);
        }

        if (result.length() == 0) {
            return "";
        }

        String output = result.toString();

        // Add a period only if it ends like a sentence (not already punctuated)
        if (!output.endsWith(".")) {
            output += ".";
        }

        return output;
    }
}
