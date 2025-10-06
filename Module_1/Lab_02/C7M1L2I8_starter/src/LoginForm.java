public class LoginForm {
    private String usernameField;
    private String passwordField;

    public LoginForm(String usernameField, String passwordField) {
        this.usernameField = usernameField;
        this.passwordField = passwordField;
    }

    public boolean submit() {
        System.out.println("Submitting login credentials...");

        return true;
    }

    public String getUsernameField() {
        return usernameField;
    }

    public void setUsernameField(String usernameField) {
        this.usernameField = usernameField;
    }

    public void setPasswordField(String passwordField) {
        this.passwordField = passwordField;
    }
}
