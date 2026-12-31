package validation;

import exception.InvalidBookingException;
import exception.InvalidLuggageException;
import exception.InvalidPassengerException;

public class BookingValidator {

    public static void validate(int passengers,
                                int luggage,
                                double distance)
            throws InvalidPassengerException,
            InvalidLuggageException,
            InvalidBookingException {

        if (passengers <= 0) {

            throw new InvalidPassengerException(
                    "Passenger count must be greater than 0.");

        }

        if (passengers > 7) {

            throw new InvalidPassengerException(
                    "Maximum 7 passengers allowed.");

        }

        if (luggage < 0) {

            throw new InvalidLuggageException(
                    "Luggage cannot be negative.");

        }

        if (distance <= 0) {

            throw new InvalidBookingException(
                    "Distance must be greater than 0.");

        }

    }

}