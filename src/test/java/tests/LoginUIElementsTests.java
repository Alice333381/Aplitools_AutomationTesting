package tests;

import extendedClasses.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginUIElementsTests extends BaseTest {

    @BeforeMethod
    public void goToLoginPage() {
        driver.get("https://demo.applitools.com/");
    }

    @Test //Happy Path
    public void testLogoIsDisplayed() {
        WebElement logo = driver.findElement(By.className("logo-w"));
        Assert.assertTrue(logo.isDisplayed(), "Logo-ul nu este afișat pe pagină!");
    }

    @Test //Happy Path
    public void testLoginButtonIsEnabled() {
        WebElement loginButton = driver.findElement(By.id("log-in"));
        Assert.assertTrue(loginButton.isEnabled(), "Butonul de login nu este activ!");
    }
}

