
package tests;

import extendedClasses.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTests extends BaseTest {
    LoginPage loginPage;

    @BeforeMethod
    public void goToLoginPage() {
        driver.get("https://demo.applitools.com/");
        loginPage = new LoginPage(driver);
    }

    @Test //Happy Path
    public void testLoginValid() {
        loginPage.enterUsername("alice");
        loginPage.enterPassword("123456789");
        loginPage.clickLogin();
        Assert.assertTrue(driver.getCurrentUrl().contains("app.html"));
    }

    @Test //Happy Path
    public void testRememberMeLabel() {
        String label = driver.findElement(By.className("form-check-label")).getText();
        Assert.assertEquals(label.trim(), "Remember Me", "Eticheta nu este cea așteptată!");
    }


    @Test //Happy Path
    public void testLoginFormTitleDisplayed() {
        WebElement formTitle = driver.findElement(By.tagName("h4"));
        String titleText = formTitle.getText();
        Assert.assertEquals(titleText, "Login Form", "Titlul formularului de login nu este corect!");
    }


    @Test //Happy Path
    public void testUsernamePlaceholder() {
        String placeholder = loginPage.getUsernamePlaceholder();
        Assert.assertEquals(placeholder, "Enter your username", "Placeholderul nu este corect!");
    }


    @Test //Happy Path
    public void testRememberMeCheckbox() {
        loginPage.checkRememberMe();
        Assert.assertTrue(loginPage.isCheckboxSelected());
    }

}



