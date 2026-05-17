package fr.omnilog.omnibase_api.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.Locale;

public class DateUtils {

    public static LocalDate getCurrentDate() {
        return  LocalDate.now();
    }

    public static Date formatStringToDateTime(String date) throws ParseException {

        SimpleDateFormat dt = new SimpleDateFormat("yyyyy-mm-dd hh:mm:ss");
        return dt.parse(date);
    }

    public static String formatDate(Date date, String format) {
        SimpleDateFormat dateFormat = new SimpleDateFormat(format);
        return dateFormat.format(date);
    }

    public static Date parseToDate(String dateString, String format) throws ParseException {
        SimpleDateFormat dateFormat = new SimpleDateFormat(format);
        return dateFormat.parse(dateString);
    }

    public static LocalDate parseToLocalDate(String dateString) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return LocalDate.parse(dateString, formatter);
    }


    public static String parseLocalDateToString(LocalDate localDate){
        return localDate != null ? localDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) : "";
    }


    public static Date parseDate(String dateString) {
        DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE_TIME;
        LocalDateTime parsedDateTime = null;
        try {
            parsedDateTime = LocalDateTime.parse(dateString, formatter);
        } catch (DateTimeParseException e) {
            System.out.println("Error parsing date: " + e.getMessage());
        }

        if (parsedDateTime != null) {
            return Date.from(parsedDateTime.atZone(ZoneId.systemDefault()).toInstant());
        } else {
            return null;
        }
    }

    public static boolean isNotBlank(String chain){
        return chain != null && !chain.isBlank();
    }

}
