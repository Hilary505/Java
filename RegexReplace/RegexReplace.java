public class RegexReplace {

    public static String removeUnits(String s) {
        // FIX: Added |$ to allow match at end of line
        return s.replaceAll("(?<=\\d)(cm|€)(?= |$)", "");
    }

    public static String removePlurals(String s) {
        // Removes e, s, x from the end of words
        return s.replaceAll("[esx]+\\b", "");
    }

   public static String obfuscateEmail(String s) {
    String[] parts = s.split("@");
    if (parts.length != 2) return s;

    String username = parts[0];
    String domain = parts[1];

    // ------------------------------
    // Rule A: USERNAME HIDING
    // ------------------------------
    
    // Check if username contains a separator (., -, or _)
    if (username.matches(".*[-._].*")) {
        // We need to find WHERE the separator is to keep the length correct.
        for (int i = 0; i < username.length(); i++) {
            char c = username.charAt(i);
            // Found the separator?
            if (c == '.' || c == '-' || c == '_') {
                // Keep everything up to and including the separator
                String prefix = username.substring(0, i + 1);
                
                // Calculate how many characters remain
                int charsToHide = username.length() - prefix.length();
                
                // Replace the rest with the exact same number of stars
                username = prefix + repeat('*', charsToHide);
                break; // Stop after the first separator
            }
        }
    } 
    else {
        // No separator logic (e.g. "jane" -> "jan*")
        if (username.length() > 3) {
            username = username.substring(0, 3) 
                     + repeat('*', username.length() - 3);
        }
    }

    // ------------------------------
    // Rule B: DOMAIN HIDING
    // ------------------------------
    String[] domainParts = domain.split("\\.");

    if (domainParts.length == 3) {
        domainParts[0] = repeat('*', domainParts[0].length());
        domainParts[2] = repeat('*', domainParts[2].length());
    } else if (domainParts.length == 2) {
        String tld = domainParts[1];
        if (!tld.equals("com") && !tld.equals("org") && !tld.equals("net")) {
            domainParts[1] = repeat('*', domainParts[1].length());
        }
        domainParts[0] = repeat('*', domainParts[0].length());
    }

    domain = String.join(".", domainParts);
    return username + "@" + domain;
}
    private static String repeat(char c, int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append(c);
        return sb.toString();
    }
}