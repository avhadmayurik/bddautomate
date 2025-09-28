package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;
import io.cucumber.java.en.*;

public class LoginSteps {
    WebDriver driver;
    LoginPage loginPage;


    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
        driver = new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");
        loginPage = new LoginPage(driver);
    }

    @When("I enter valid username and password")
    public void i_enter_valid_username_and_password() {
        loginPage.enterUsername("student");
        loginPage.enterPassword("Password123");
    }

    @And("I click the login button")
    public void i_click_the_login_button() {
        loginPage.clickLoginBtn();
    }

    @Then("I should see a success message")
    public void i_should_see_a_success_message() {
        boolean result = loginPage.isLoginSuccessful();
        assert result : "Login failed!";
        driver.quit();
    }
}