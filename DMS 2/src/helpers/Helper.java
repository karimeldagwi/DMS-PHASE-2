package helpers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;

public class Helper {
    private static final int MIN_ALLOWED_YEAR = 1900;
    private static final int MAX_YEAR_OFFSET = 10;

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Validates that a license plate matches the ABC123 format.
    */
    public static boolean licensePlateFormatCheck(String licensePlate) {
        if (licensePlate == null) {
            return false;
        }

        String normalized = licensePlate.trim();
        return normalized.matches("^[A-Za-z]{3}\\d{3}$");
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Validates that text is a real date in dd/MM/yyyy format using strict parsing.
    */
    public static boolean dateFormatCheck(String dateText) {
        return parseValidatedDate(dateText) != null;
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 24, 2026

        Explain: Parses a valid date in dd/MM/yyyy format and rejects years outside
        the supported range.
    */
    public static LocalDate parseValidatedDate(String dateText) {
        if (dateText == null) {
            return null;
        }

        String normalized = dateText.trim();
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd/MM/uuuu")
                .withResolverStyle(ResolverStyle.STRICT);

        try {
            LocalDate parsedDate = LocalDate.parse(normalized, dateFormat);
            int maxAllowedYear = LocalDate.now().getYear() + MAX_YEAR_OFFSET;

            if (parsedDate.getYear() < MIN_ALLOWED_YEAR || parsedDate.getYear() > maxAllowedYear) {
                return null;
            }

            return parsedDate;
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 24, 2026

        Explain: Returns the supported year range message used for date validation.
    */
    public static String getDateYearRangeMessage() {
        return "Year must be between " + MIN_ALLOWED_YEAR + " and " + (LocalDate.now().getYear() + MAX_YEAR_OFFSET) + ".";
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 24, 2026

        Explain: Reads an integer from the console and keeps prompting until the
        user enters a valid whole number.
    */
    public static int readInt(Scanner input, String prompt, String invalidMessage) {
        while (true) {
            System.out.println(prompt);
            String userInput = input.nextLine().trim();

            try {
                return Integer.parseInt(userInput);
            } catch (NumberFormatException e) {
                System.out.println(invalidMessage);
            }
        }
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 24, 2026

        Explain: Reads a non-negative integer from the console and keeps prompting
        until the value is valid.
    */
    public static int readNonNegativeInt(Scanner input, String prompt, String invalidMessage) {
        while (true) {
            int value = readInt(input, prompt, invalidMessage);
            if (value >= 0) {
                return value;
            }

            System.out.println("Value must be 0 or greater.");
        }
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 24, 2026

        Explain: Reads a non-negative decimal number from the console and keeps
        prompting until the value is valid.
    */
    public static double readNonNegativeDouble(Scanner input, String prompt, String invalidMessage) {
        while (true) {
            System.out.println(prompt);
            String userInput = input.nextLine().trim();

            try {
                double value = Double.parseDouble(userInput);
                if (value >= 0) {
                    return value;
                }

                System.out.println("Value must be 0 or greater.");
            } catch (NumberFormatException e) {
                System.out.println(invalidMessage);
            }
        }
    }
}
