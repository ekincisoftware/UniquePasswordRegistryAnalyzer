public class PasswordEntry {
    private String username;
    private String password;
    private int strengthScore;
    private String strengthLabel;

    public PasswordEntry(String username, String password, int strengthScore, String strengthLabel) {
        this.username = username;
        this.password = password;
        this.strengthScore = strengthScore;
        this.strengthLabel = strengthLabel;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public int getStrengthScore() {
        return strengthScore;
    }

    public String getStrengthLabel() {
        return strengthLabel;
    }

    public void setPassword(String password, int strengthScore, String strengthLabel) {
        this.password = password;
        this.strengthScore = strengthScore;
        this.strengthLabel = strengthLabel;
    }

    @Override
    public String toString() {
        return "Username: " + username +
                " | Password: " + password +
                " | Score: " + strengthScore +
                " | Strength: " + strengthLabel;
    }
}
