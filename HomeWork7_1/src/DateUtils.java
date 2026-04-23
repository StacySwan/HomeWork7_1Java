import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.function.Predicate;
import java.util.function.BiFunction;

public class DateUtils {
    public static void main(String[] args) {

        Predicate<Integer> isLeapYear = year ->
                (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

        int year = 2020;
        System.out.println(year + " год является високосным? " + isLeapYear.test(year));


        BiFunction<LocalDate, LocalDate, Long> daysBetween = (start, end) ->
                ChronoUnit.DAYS.between(start, end);

        LocalDate startDate = LocalDate.of(2023, 1, 1);
        LocalDate endDate = LocalDate.of(2023, 1, 10);
        long days = daysBetween.apply(startDate, endDate);
        System.out.println("Количество дней между " + startDate + " и " + endDate + ": " + days);


        BiFunction<LocalDate, LocalDate, Long> weeksBetween = (start, end) ->
                ChronoUnit.WEEKS.between(start, end);

        long weeks = weeksBetween.apply(startDate, endDate);
        System.out.println("Количество полных недель между " + startDate + " и " + endDate + ": " + weeks);

        
        LocalDate date = LocalDate.of(1969, 7, 20);
        String dayOfWeek = date.getDayOfWeek().name();
        System.out.println("20 июля 1969 года — " + dayOfWeek);
    }
}