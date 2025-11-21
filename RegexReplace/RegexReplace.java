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

        // FIX: Changed logic to mask AFTER separator
        if (username.matches(".*[-._].*")) {
             // Regex explanation: 
             // (?<=[-._]) lookbehind for separator
             // .* matches the rest of the string
             username = username.replaceAll("(?<=[-._]).*", "***");
        } 
        else {
            // FIX: Changed logic to match "jan*" style
            if (username.length() > 3) {
                username = username.substring(0, 3) 
                         + repeat('*', username.length() - 3);
            }
        }

        // Domain logic (This part looked mostly correct in your original code 
        // regarding the rules, assuming standard logic)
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