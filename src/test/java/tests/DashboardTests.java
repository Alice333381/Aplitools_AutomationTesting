package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import extendedClasses.BaseTest;
import pages.LoginPage;

public class DashboardTests extends BaseTest {
    LoginPage loginPage;

    @BeforeMethod
    public void loginBeforeEachTest() {
        driver.get("https://demo.applitools.com/");
        loginPage = new LoginPage(driver);
        loginPage.enterUsername("alice");
        loginPage.enterPassword("123456789");
        loginPage.clickLogin();
    }

    @Test //Happy Path
    public void testDashboardTitle() {
        String title = driver.getTitle();
        Assert.assertTrue(title.contains("ACME demo app"), "Titlul nu conține 'ACME demo app'");
    }

    @Test //Happy Path
    public void testFinancialOverviewVisible() {
        boolean isHeaderPresent = driver.getPageSource().contains("Financial Overview");
        Assert.assertTrue(isHeaderPresent, "Textul 'Financial Overview' nu este afișat");
    }

    @Test //Unhappy Path
    public void testLogoutButtonNotPresent() {
        boolean isPresent = driver.getPageSource().contains("Log Out");
        Assert.assertFalse(isPresent, "Log Out nu ar trebui să fie prezent");
    }

    @Test //Unhappy Path
    public void testNonExistentElementIsNotDisplayed() {
        try {
            boolean elementFound = driver.findElement(By.id("nonExistentElement")).isDisplayed();
            Assert.assertFalse(elementFound, "Elementul inexistent este afișat, ceea ce nu este corect!");
        } catch (NoSuchElementException e) {
            Assert.assertTrue(true);
        }
    }
}

