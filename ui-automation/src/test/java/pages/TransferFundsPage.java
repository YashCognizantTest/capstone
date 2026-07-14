package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TransferFundsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By amountInput = By.id("amount");
    private final By fromAccount = By.id("fromAccountId");
    private final By toAccount = By.id("toAccountId");
    private final By transferButton = By.cssSelector("input[value='Transfer']");
    private final By confirmationTitle = By.xpath("//h1[contains(text(),'Transfer Complete')]");

    public TransferFundsPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void transferAmount(String amount) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(amountInput)).sendKeys(amount);
        Select from = new Select(driver.findElement(fromAccount));
        Select to = new Select(driver.findElement(toAccount));

        if (from.getOptions().size() < 2 || to.getOptions().size() < 2) {
            throw new IllegalStateException("Transfer test requires at least two accounts.");
        }

        from.selectByIndex(0);
        to.selectByIndex(1);
        driver.findElement(transferButton).click();
    }

    public boolean isConfirmationDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationTitle)).isDisplayed();
    }
}
