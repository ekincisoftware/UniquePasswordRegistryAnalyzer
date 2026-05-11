public class PasswordAnalyzer {
    public int calculateStrengthScore(String password) {
        int score = 0;

        if (password.length() >= 8) {
            score += 20;
        }

        if (password.length() >= 12) {
            score += 20;
        }

        if (containsUppercase(password)) {
            score += 15;
        }

        if (containsLowercase(password)) {
            score += 15;
        }

        if (containsDigit(password)) {
            score += 15;
        }

        if (containsSpecialCharacter(password)) {
            score += 15;
        }

        return score;
    }

    public String getStrengthLabel(int score) {
        if (score < 40) {
            return "Weak";
        } else if (score < 75) {
            return "Medium";
        } else {
            return "Strong";
        }
    }

    public void analyzePassword(String password) {
        int score = calculateStrengthScore(password);
        String label = getStrengthLabel(score);

        System.out.println("\n--- Password Analysis ---");
        System.out.println("Password: " + password);
        System.out.println("Strength score: " + score);
        System.out.println("Strength level: " + label);

        if (password.length() < 8) {
            System.out.println("- Use at least 8 characters.");
        }

        if (!containsUppercase(password)) {
            System.out.println("- Add at least one uppercase letter.");
        }

        if (!containsLowercase(password)) {
            System.out.println("- Add at least one lowercase letter.");
        }

        if (!containsDigit(password)) {
            System.out.println("- Add at least one number.");
        }

        if (!containsSpecialCharacter(password)) {
            System.out.println("- Add at least one special character.");
        }
    }

    private boolean containsUppercase(String password) {
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                return true;
            }
        }
        return false;
    }

    private boolean containsLowercase(String password) {
        for (char c : password.toCharArray()) {
            if (Character.isLowerCase(c)) {
                return true;
            }
        }
        return false;
    }

    private boolean containsDigit(String password) {
        for (char c : password.toCharArray()) {
            if (Character.isDigit(c)) {
                return true;
            }
        }
        return false;
    }

    private boolean containsSpecialCharacter(String password) {
        for (char c : password.toCharArray()) {
            if (!Character.isLetterOrDigit(c)) {
                return true;
            }
        }
        return false;
    }
}
