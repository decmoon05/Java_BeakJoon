import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Beak_10699 {
    public static void main(String[] args) {
        LocalDate lt = LocalDate.now();
        LocalDate koreaNow = LocalDate.now(ZoneId.of("Asia/Tokyo"));
        출처: https://hianna.tistory.com/607 [어제 오늘 내일:티스토리]

        System.out.println(koreaNow);

    }
}
