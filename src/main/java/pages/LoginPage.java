package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    private WebDriver driver;
    private By usernameTextbox = By.id("Email");
    private  By passwordTextbox = By.id("Password");
    private  By LoginButton = By.xpath("//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/form/div[3]/button");

    public LoginPage(WebDriver driver)
    {
        this.driver = driver;
    }
    public void enterUserName(String username)
    {
        driver.findElement(usernameTextbox).clear();
        driver.findElement(usernameTextbox).sendKeys(username);
    }
    public void enterPassword(String password)
    {
        driver.findElement(passwordTextbox).clear();
        driver.findElement(passwordTextbox).sendKeys(password);
    }
    public void clickLogin()
    {
        driver.findElement(LoginButton).click();

    }
}
