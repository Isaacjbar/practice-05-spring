package practice_05_spring.jbar.utils;

import java.time.LocalDate;
import java.time.Period;

public class CurpValidator {

    // CURP structure (18 chars):
    // [0-3]  = letters from name
    // [4-5]  = birth year (YY)
    // [6-7]  = birth month (MM)
    // [8-9]  = birth day (DD)
    // [10]   = sex (H/M)
    // [11-13] = state code
    // [14-16] = consonants from name
    // [17]   = verification digit

    public static boolean isValidLength(String curp) {
        return curp != null && curp.length() == 18;
    }

    public static LocalDate extractBirthDateFromCurp(String curp) {
        int year  = Integer.parseInt(curp.substring(4, 6));
        int month = Integer.parseInt(curp.substring(6, 8));
        int day   = Integer.parseInt(curp.substring(8, 10));

        int currentYY = LocalDate.now().getYear() % 100;
        year = (year <= currentYY) ? 2000 + year : 1900 + year;

        return LocalDate.of(year, month, day);
    }

    public static boolean birthDateMatchesCurp(String curp, LocalDate birthDate) {
        LocalDate curpDate = extractBirthDateFromCurp(curp);
        return curpDate.equals(birthDate);
    }

    public static boolean ageMatchesBirthDate(int age, LocalDate birthDate) {
        int calculated = Period.between(birthDate, LocalDate.now()).getYears();
        return calculated == age;
    }
}
