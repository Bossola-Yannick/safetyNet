package SafetyNet.SafetyNetAlert.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.Date;

public class CalculateAge {
    public int calculateAge(String birthday) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
        Date formatbirthday = sdf.parse(birthday);
        LocalDate birth = LocalDate.ofInstant(formatbirthday.toInstant(), ZoneId.systemDefault());
        LocalDate now = LocalDate.now();
        return Period.between(birth, now).getYears();
    }
}
