package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OpenAccountPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By accountType = By.id("type");
    private final By fromAccount = By.id("fromAccountId");
    private final By openButton = By.cssSelector("input[value='Open New Account']");
    private final By confirmationTitle = By.xpath("//h1[contains(text(),'Account Opened')]");
    private final By newAccountId = By.id("newAccountId");

    public OpenAccountPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void openSavingsAccount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(accountType));
        new Select(driver.findElement(accountType)).selectByVisibleText("SAVINGS");
        wait.until(ExpectedConditions.elementToBeClickable(fromAccount));
        driver.findElement(openButton).click();
    }

    public boolean isConfirmationDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationTitle)).isDisplayed();
    }

    public String getNewAccountId() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(newAccountId)).getText();
    }
}
