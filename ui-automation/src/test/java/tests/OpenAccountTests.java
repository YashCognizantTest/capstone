package tests;

import base.BaseTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.AccountsOverviewPage;
import pages.HomePage;
import pages.OpenAccountPage;
import utils.Configs;
import utils.ScreenshotUtil;

public class OpenAccountTests extends BaseTest {

    @Test
    public void openNewSavingsAccountSuccessfully() {
        // Assertions.assertFalse(getUsername().startsWith("[INSERT"), "Set PARABANK_USERNAME before running.");
        // Assertions.assertFalse(getPassword().startsWith("[INSERT"), "Set PARABANK_PASSWORD before running.");

        HomePage home = new HomePage(driver, wait);
        home.login(Configs.DEFAULT_USERNAME, Configs.DEFAULT_PASSWORD);

        AccountsOverviewPage accounts = new AccountsOverviewPage(driver, wait);
        Assertions.assertTrue(accounts.isLoaded());

        OpenAccountPage openAccount = accounts.clickOpenNewAccount();
        openAccount.openSavingsAccount();

        Assertions.assertTrue(openAccount.isConfirmationDisplayed(), "Account opened confirmation should display.");
        Assertions.assertFalse(openAccount.getNewAccountId().isBlank(), "New account id should be displayed.");
        ScreenshotUtil.takeScreenshot(driver, "open_new_savings_account");
    }
}
