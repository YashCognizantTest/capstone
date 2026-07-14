package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegisterPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By firstName = By.id("customer.firstName");
    private final By lastName = By.id("customer.lastName");
    private final By address = By.id("customer.address.street");
    private final By city = By.id("customer.address.city");
    private final By state = By.id("customer.address.state");
    private final By zipCode = By.id("customer.address.zipCode");
    private final By phone = By.id("customer.phoneNumber");
    private final By ssn = By.id("customer.ssn");
    private final By username = By.id("customer.username");
    private final By password = By.id("customer.password");
    private final By confirmPassword = By.id("repeatedPassword");
    private final By registerButton = By.cssSelector("input[value='Register']");
    private final By welcomeTitle = By.cssSelector("#rightPanel h1.title");
    private final By logoutLink = By.linkText("Log Out");

    public RegisterPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void registerValidCustomer(String uniqueUsername, String pwd) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys("Yash");
        driver.findElement(lastName).sendKeys("Ven");
        driver.findElement(address).sendKeys("123 QA Street");
        driver.findElement(city).sendKeys("Toronto");
        driver.findElement(state).sendKeys("ON");
        driver.findElement(zipCode).sendKeys("M5V1A1");
        driver.findElement(phone).sendKeys("4165551234");
        driver.findElement(ssn).sendKeys("123456789");
        driver.findElement(username).sendKeys(uniqueUsername);
        driver.findElement(password).sendKeys(pwd);
        driver.findElement(confirmPassword).sendKeys(pwd);
        driver.findElement(registerButton).click();
    }

    
    public String getWelcomeText() {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.linkText("Log Out")));

        return driver.findElement(welcomeTitle).getText();
    }

    
    public boolean isRegistrationSuccessful() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(logoutLink))
                .isDisplayed();
    }


}
