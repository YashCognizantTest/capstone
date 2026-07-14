package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class AccountsOverviewPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By accountsOverviewTitle = By.xpath("//h1[contains(text(),'Accounts Overview')]");
    private final By openNewAccountLink = By.linkText("Open New Account");
    private final By transferFundsLink = By.linkText("Transfer Funds");
    private final By accountLinks = By.cssSelector("#accountTable a");

    public AccountsOverviewPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public boolean isLoaded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(accountsOverviewTitle)).isDisplayed();
    }

    public OpenAccountPage clickOpenNewAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(openNewAccountLink)).click();
        return new OpenAccountPage(driver, wait);
    }

    public TransferFundsPage clickTransferFunds() {
        wait.until(ExpectedConditions.elementToBeClickable(transferFundsLink)).click();
        return new TransferFundsPage(driver, wait);
    }

    public int getAccountCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("accountTable")));
        List<WebElement> accounts = driver.findElements(accountLinks);
        return accounts.size();
    }
}
