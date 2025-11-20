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

    String lower = stringDate.toLowerCase();
    boolean isPM = lower.contains("pm") || lower.contains("soir");


      if (isPM && hour < 12) {
        hour += 12;
    }


    return LocalTime.of(hour, minute, second);
}

}