package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    private WebDriver driver;

    private By usernameField = By.id("username");
    private By passwordField = By.id("password");
    private By loginButton = By.id("log-in");
    private By rememberMeCheckbox = By.className("form-check-input");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public void checkRememberMe() {
        WebElement checkbox = driver.findElement(rememberMeCheckbox);
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    public boolean isCheckboxSelected() {
        return driver.findElement(rememberMeCheckbox).isSelected();
    }

    public boolean isErrorMessageDisplayed() {
        return driver.getPageSource().contains("Invalid"); // Sau orice mesaj de eroare apare
    }

    public String getUsernamePlaceholder() {
        return driver.findElement(By.id("username")).getAttribute("placeholder");
    }
}


