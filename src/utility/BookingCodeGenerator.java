package utility;

import java.time.LocalDateTime;
import java.time.format.TextStyle;
import java.util.Locale;

public class BookingCodeGenerator {

    private static int counter = 1;

    public static String generateBookingCode() {

        LocalDateTime now = LocalDateTime.now();

        String day =
                now.getDayOfWeek()
                        .getDisplayName(
                                TextStyle.SHORT,
                                Locale.ENGLISH)
                        .toUpperCase();

        String date =
                String.format("%02d%02d%02d",
                        now.getDayOfMonth(),
                        now.getMonthValue(),
                        now.getYear()%100);

        String time =
                String.format("%02d%02d",
                        now.getHour(),
                        now.getMinute());

        return "BK-"
                + day
                + "-"
                + date
                + "-"
                + time
                + "-"
                + String.format("%03d",counter++);

    }

}