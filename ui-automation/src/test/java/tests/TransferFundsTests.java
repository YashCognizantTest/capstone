package tests;

import base.BaseTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.AccountsOverviewPage;
import pages.HomePage;
import pages.TransferFundsPage;
import utils.Configs;
import utils.ScreenshotUtil;

public class TransferFundsTests extends BaseTest {

    @Test
    public void transferFundsSuccessfully() {
        // Assertions.assertFalse(getUsername().startsWith("[INSERT"), "Set PARABANK_USERNAME before running.");
        // Assertions.assertFalse(getPassword().startsWith("[INSERT"), "Set PARABANK_PASSWORD before running.");

        HomePage home = new HomePage(driver, wait);
        home.login(Configs.DEFAULT_USERNAME, Configs.DEFAULT_PASSWORD);

        AccountsOverviewPage accounts = new AccountsOverviewPage(driver, wait);
        Assertions.assertTrue(accounts.isLoaded());
        //System.out.println("Number of accounts: " + accounts.size());
        System.out.println("Account count = " + accounts.getAccountCount());
        Assertions.assertTrue(accounts.getAccountCount() >= 2, "Transfer test requires at least two accounts.");

        TransferFundsPage transfer = accounts.clickTransferFunds();
        transfer.transferAmount("1.00");


        Assertions.assertTrue(transfer.isConfirmationDisplayed(), "Transfer confirmation should display.");
        ScreenshotUtil.takeScreenshot(driver, "transfer_funds_success");
    }
}
