public class Login {
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private boolean loggedIn = false;

    public Login(String username, String password, String firstName, String lastName) {
        this.username = username;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    /**
     * Checks if username is correctly formatted (contains _ and is no more than 5 chars).
     */
    public boolean checkUserName() {
        return username != null && username.contains("_") && username.length() <= 5;
    }

    /**
     * Checks if password meets complexity requirements:
     * At least 8 chars, contains uppercase, number, and special character.
     */
    public boolean checkPasswordComplexity() {
        if (password == null || password.length() < 8) return false;
        boolean hasUpper = false, hasDigit = false, hasSpecial = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            if (Character.isDigit(c)) hasDigit = true;
            if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }
        return hasUpper && hasDigit && hasSpecial;
    }

    /**
     * Attempts login with the provided credentials.
     */
    public String loginUser(String inputUsername, String inputPassword) {
        if (inputUsername.equals(username) && inputPassword.equals(password)) {
            loggedIn = true;
            return "Welcome " + firstName + " " + lastName + ", it is great to see you again.";
        }
        loggedIn = false;
        return "Username or password incorrect, please try again.";
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }

    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName; }
}
