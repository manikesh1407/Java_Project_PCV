//public class SecurityValidator {
    public class SecurityValidator {

    public boolean isValid(UserAccount user) {
        String password = user.getPassword();

        // Check minimum length
        if (password.length() < 8) {
            return false;
        }

        boolean hasDigit = false;
        boolean hasUppercase = false;

        // Loop through characters
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (Character.isDigit(ch)) {
                hasDigit = true;
            }

            if (Character.isUpperCase(ch)) {
                hasUppercase = true;
            }
        }

        // Final validation
        return hasDigit && hasUppercase;
    }
}
    
//}
