public class CleanExtract {
    public static String extract(String s) {
        if (s == null) {
            return null;
        }

        String[] parts = s.split("\\|", -1);
        StringBuilder result = new StringBuilder();

        for (String part : parts) {
            String  processed = cleanParts(part.trim());
            if (!processed.isEmpty()) {
                if (result.length() > 0) {
                    result.append(" ");
                }
                result.append(processed);
            }
        }
        return result.toString();
    }

    private static  String cleanParts(String parts) {
        if (parts.isEmpty()) {
            return "";
        }
        int firstDot = parts.indexOf('.');
        int lastDot = parts.lastIndexOf('.');
        if (firstDot == -1) {
            return parts;
        }
        if (firstDot == lastDot){
            return parts.substring(firstDot + 1).trim();
        }
        return parts.substring(firstDot + 1, lastDot).trim();    
    }
}
