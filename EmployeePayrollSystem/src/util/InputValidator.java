package util;

public class InputValidator {

    public static boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }

    public static boolean isPositiveSalary(double sal) {
        return sal > 0;
    }
}
