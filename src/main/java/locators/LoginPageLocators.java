
package locators;

import org.openqa.selenium.By;

public class LoginPageLocators {
    private final By usernameField = By.id("username");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("log-in");
    private final By rememberMeCheckbox = By.className("form-check-input");
    private final By errorMessage = By.className("alert-warning");

    public By getUsernameField() {
        return usernameField;
    }

    public By getPasswordField() {
        return passwordField;
    }

    public By getLoginButton() {
        return loginButton;
    }

    public By getRememberMeCheckbox() {
        return rememberMeCheckbox;
    }

    public By getErrorMessage() {
        return errorMessage;
    }
}
