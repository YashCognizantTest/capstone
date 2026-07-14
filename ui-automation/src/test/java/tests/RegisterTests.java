package tests;

import base.BaseTest;

import java.util.Random;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.HomePage;
import pages.RegisterPage;
import utils.ScreenshotUtil;
import java.util.UUID;

public class RegisterTests extends BaseTest {

    Random random = new Random();

    @Test
    public void registerNewCustomerSuccessfully() {
        String uniqueUsername = "capstone_" + UUID.randomUUID().toString().substring(0, 8);
        String password = "Password123!";

        System.out.println("Step 1");
        HomePage home = new HomePage(driver, wait);

        System.out.println("Step 2");
        RegisterPage register = home.clickRegister();

        System.out.println("Step 3");
        register.registerValidCustomer(uniqueUsername, password);

        //String welcomeText = register.getWelcomeText();

        System.out.println("Step 4");
        Assertions.assertTrue(
                register.isRegistrationSuccessful(),
                "Registration was not successful."
        );


        // Assertions.assertTrue(
        //         welcomeText.toLowerCase().contains("welcome") || welcomeText.toLowerCase().contains(uniqueUsername.toLowerCase()),
        //         "Registration should show a welcome or account-created page. Actual: " + welcomeText
        // );
        ScreenshotUtil.takeScreenshot(driver, "register_new_customer");
    }
}
