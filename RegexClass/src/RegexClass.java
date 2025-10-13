import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexClass {


    public boolean isValidPhoneNumber(String phoneNumber) {

        if (phoneNumber == null || phoneNumber.isBlank()) {
            return false;

        }


        String regex = "^(\\(\\d{3}\\)|\\d{3})[-.\\s]?\\d{3}[-./\\s]?\\d{3}$";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(phoneNumber);

        return matcher.matches();


    }
}
