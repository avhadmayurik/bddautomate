package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    // 🔐 Locators (kept private for encapsulation)
    private By username = By.id("username");
    private By password = By.id("password");
    private By loginBtn = By.xpath("//*[@id=\"submit\"]");
    private By successMessage = By.tagName("h1");

    // 🏗️ Constructor to initialize WebDriver
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // 🧪 Actions
    public void enterUsername(String student) {
        driver.findElement(username).sendKeys(student);
    }

    public void enterPassword(String passwordValue) {
        driver.findElement(password).sendKeys(passwordValue);
    }

    public void clickLoginBtn() {
        driver.findElement(loginBtn).click();
    }

    public boolean isLoginSuccessful() {
        String message = driver.findElement(successMessage).getText();
        return message.contains("Logged In Successfully");
    }
}