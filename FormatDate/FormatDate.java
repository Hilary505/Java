import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
public class FormatDate {

    public static String formatToFullText(LocalDateTime dateTime) {
        if(dateTime == null){
            return null;
        }
    String datePart = dateTime.format(DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.FRENCH));
    int hour = dateTime.getHour();
    int minute = dateTime.getMinute();
    int second = dateTime.getSecond();

    return "Le " + datePart.replace(" "," ").replace(" "," ").replaceFirst(" "," ")
            .replace(" " + dateTime.getYear(), " de l'an " + dateTime.getYear()) +
            " a " + hour + "h" + minute + "m et " + second + "s";

    }

    public static String formatSimple(LocalDate date) {
        if (date == null) {
            return null;
        }
        return date.format(DateTimeFormatter.ofPattern("MMMM d yyyy", Locale.ITALIAN));
    }

    public static String formatIso(LocalTime time) {
        if (time == null){
            return null;
        }
        return time.format(DateTimeFormatter.ofPattern("HH:mm:ss.n"));
    }
}