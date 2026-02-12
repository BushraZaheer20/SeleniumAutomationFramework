package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    @Test
    public void testValidLogin()
    {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUserName("admin@yourstore.com");
        loginPage.enterPassword("admin");
        loginPage.clickLogin();
        System.out.println("The title of page is " + driver.getTitle());
        Assert.assertEquals(driver.getTitle(),"Just a moment...");
    }
}
