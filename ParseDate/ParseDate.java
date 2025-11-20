import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.LocalTime;
import java.util.Locale;


public class ParseDate {

    public static LocalDateTime parseIsoFormat(String stringDate) {
        return LocalDateTime.parse(stringDate);
    }

    public static LocalDate parseFullTextFormat(String stringDate) {
        if (stringDate == null || stringDate.isEmpty()) {
        return null;
    }
    
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE d MMMM yyyy") .withLocale(Locale.FRENCH);
        return LocalDate.parse(stringDate, formatter); 
    }

   public static LocalTime parseTimeFormat(String stringDate) {
    if (stringDate == null || stringDate.isEmpty()){
        return null;
    }
    String digits = stringDate.replaceAll("\\D+", " ").trim();
    String[] parts = digits.split(" ");

    int hour = Integer.parseInt(parts[0]);
    int minute = Integer.parseInt(parts[1]);
    int second = Integer.parseInt(parts[2]);

   // ... (getting hour, minute, second) ...

String lower = stringDate.toLowerCase();
boolean isPM = lower.contains("pm") || lower.contains("soir") || lower.contains("evening");
boolean isAM = lower.contains("am") || lower.contains("morning"); 
// Note: You must handle AM explicitly too if the input is "12 hours in the morning"

// --- Conversion Logic ---

if (isPM && hour < 12) {
    // e.g., 6 PM -> 18
    hour += 12; 
} else if (isAM && hour == 12) {
    // e.g., 12 AM (midnight) -> 0
    hour = 0;
} 
// If it's 12 PM, hour remains 12.
// If it's AM and hour is 1-11, hour remains 1-11.

return LocalTime.of(hour, minute, second);
}

}