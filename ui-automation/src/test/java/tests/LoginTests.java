package tests;

import base.BaseTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.AccountsOverviewPage;
import pages.HomePage;
import utils.Configs;
import utils.ScreenshotUtil;

public class LoginTests extends BaseTest {

    @Test
    public void validLoginDisplaysAccountsOverview() {
        // Assertions.assertFalse(getUsername().startsWith("[INSERT"), "Set PARABANK_USERNAME before running.");
        // Assertions.assertFalse(getPassword().startsWith("[INSERT"), "Set PARABANK_PASSWORD before running.");

        HomePage home = new HomePage(driver, wait);
        home.login(Configs.DEFAULT_USERNAME, Configs.DEFAULT_PASSWORD);

        AccountsOverviewPage accounts = new AccountsOverviewPage(driver, wait);
        Assertions.assertTrue(accounts.isLoaded(), "Accounts Overview page should display after valid login.");
        ScreenshotUtil.takeScreenshot(driver, "valid_login_accounts_overview");
    }

    @Test
    public void invalidLoginDisplaysErrorMessage() {
        HomePage home = new HomePage(driver, wait);
        home.login("invalid_user_capstone", "invalid_password");

        Assertions.assertTrue(home.isErrorDisplayed(), "Error message should display for invalid login.");
        Assertions.assertFalse(home.getErrorText().isBlank(), "Error message should not be blank.");
        ScreenshotUtil.takeScreenshot(driver, "invalid_login_error");
    }
}
