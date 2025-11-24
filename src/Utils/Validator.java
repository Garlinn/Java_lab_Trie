package Utils;

public class Validator {

    public static String normalize(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Input cannot be null");
        }
        return str.trim().toLowerCase();
    }

    public static void validateNotEmpty(String str) {
        if (str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException("Input cannot be empty");
        }
    }

    public static void validateOnlyLetters(String str) {
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);

            if ( c < 'A' || (c > 'Z' && c < 'a') || c > 'z') {
                throw new IllegalArgumentException(
                        "Invalid character: '" + c + "'. Allowed: A–z only"
                );
            }
        }
    }

    public static String validateWord(String str) {
        str = normalize(str);
        validateNotEmpty(str);
        validateOnlyLetters(str);
        return str;
    }

    public static int validateMenuChoice(String input) {
        try {
            int choice = Integer.parseInt(input.trim());
            if (choice < 0 || choice > 6) {
                throw new IllegalArgumentException("Choice must be between 0 and 6");
            }
            return choice;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Menu input must be a number");
        }
    }
}
