package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.cdimascio.dotenv.Dotenv;

import java.time.Duration;

import static org.junit.Assert.*;

public class LoginSteps {
    private WebDriver driver;
    private WebDriverWait wait;
    private final String baseUrl = "https://parabank.parasoft.com/parabank/index.htm";

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("I am on the ParaBank home page")
    public void iAmOnTheParaBankHomePage() {
        driver.get(baseUrl);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
    }

    @When("I log in with valid credentials")
    public void iLogInWithValidCredentials() {
        //load the env file
        Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
        //fetch the variables 
        String username = dotenv.get("PARABANK_USERNAME", "[INSERT_VALID_USERNAME]");
        String password = dotenv.get("PARABANK_PASSWORD", "[INSERT_VALID_PASSWORD]");

        assertFalse("Set PARABANK_USERNAME before running.",username.startsWith("[INSERT"));
        assertFalse("Set PARABANK_PASSWORD before running.", password.startsWith("[INSERT"));
        login(username, password);
    }

    @When("I log in with username {string} and password {string}")
    public void iLogInWithUsernameAndPassword(String username, String password) {
        login(username, password);
    }

    @Then("I should see the accounts overview page")
    public void iShouldSeeTheAccountsOverviewPage() {
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[contains(text(),'Accounts Overview')]")
        )).isDisplayed());
    }

    @Then("I should see a login error message")
    public void iShouldSeeALoginErrorMessage() {
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error"))).isDisplayed());
    }

    private void login(String username, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.cssSelector("input[value='Log In']")).click();
    }
}
