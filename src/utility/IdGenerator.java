package utility;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

public class IdGenerator {

    private static Random random = new Random();

    public static String customerId() {

        String date =
                new SimpleDateFormat("ddMMyy")
                        .format(new Date());

        return "CUS" + date + (100 + random.nextInt(900));

    }

    public static String driverId() {

        String date =
                new SimpleDateFormat("ddMMyy")
                        .format(new Date());

        return "DRV" + date + (100 + random.nextInt(900));

    }

    public static String bookingId() {

        String date =
                new SimpleDateFormat("ddMMyy")
                        .format(new Date());

        return "BK" + date + (100 + random.nextInt(900));

    }

}