package StepDefs;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.Assert.assertEquals;

public class MyStepdefs {

    public WebDriver driver;

    @Before
    public void setUp() {
    }

    @Given("the user are using {string} as browser")
    public void theUserAreUsingAsBrowser(String browser) {
        if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }
    }

    @And("the user is on the registration page {string}")
    public void theUserIsOnTheRegistrationPage(String webPage) {
        driver.get(webPage);
    }

    @When("the user sign in date of birth {string}")
    public void theUserSignInDateOfBirth(String dateOfBirth) {
        driver.findElement(By.cssSelector("[name='DateOfBirth']")).sendKeys(dateOfBirth);
    }

    @And("the user enters first name {string} and last name {string}")
    public void theUserEntersFirstNameAndLastName(String firstName, String lastName) {
        driver.findElement(By.cssSelector("#member_firstname")).sendKeys(firstName);
        driver.findElement(By.cssSelector("#member_lastname")).sendKeys(lastName);
    }

    @And("the user enters email {string} and confirms email {string}")
    public void theUserEntersEmailAndConfirmsEmail(String email, String confirmedEmail) {
        driver.findElement(By.cssSelector("[name='EmailAddress']")).sendKeys(email);
        driver.findElement(By.cssSelector("[name='ConfirmEmailAddress']")).sendKeys(confirmedEmail);
    }

    @And("the user enters password {string} and confirms password {string}")
    public void theUserEntersPasswordAndConfirmsPassword(String password, String confirmedPassword) throws InterruptedException {
        driver.findElement(By.cssSelector("[name='Password']")).sendKeys(password);
        driver.findElement(By.cssSelector("[name='ConfirmPassword']")).sendKeys(confirmedPassword);
        Thread.sleep(1000);
    }

    @And("the user accepts all terms and conditions")
    public void theUserAcceptsAllTermsAndConditions() {
        click(driver, By.cssSelector("[for='sign_up_25']"));
//        WebElement termsAndCondition = driver.findElement(By.cssSelector("[for='sign_up_25']"));
//        termsAndCondition.click();
        click(driver, By.cssSelector("[for='sign_up_26']"));
//        WebElement over18 = driver.findElement(By.cssSelector("[for='sign_up_26']"));
//        over18.click();
        click(driver, By.cssSelector("[for='fanmembersignup_agreetocodeofethicsandconduct']"));
//        WebElement ethicsAndConducts = driver.findElement(By.cssSelector("[for='fanmembersignup_agreetocodeofethicsandconduct']"));
//        ethicsAndConducts.click();

    }

    @And("the user clicks on {string}")
    public void theUserClicksOn(String buttonName) {
        if (buttonName.equalsIgnoreCase("confirm and join")) {
           click(driver,By.cssSelector("[name='join']") );
           // driver.findElement(By.cssSelector("[name='join']")).click();
        }
    }

    @Then("the user get the title {string}")
    public void theUserGetTheTitle(String expected) {
        String actual = driver.findElement(By.cssSelector("[class='btn red  margin-bottom-20']")).getText();
        System.out.println(actual);
        assertEquals(expected, actual);
    }
    @And("the user chooses to {string} the terms and condition")
    public void theUserChoosesToTheTermsAndCondition(String choice) {
        if (choice.equalsIgnoreCase("accepts")){
            click(driver, By.cssSelector("[for='sign_up_25']"));
            click(driver, By.cssSelector("[for='sign_up_26']"));
            click(driver, By.cssSelector("[for='fanmembersignup_agreetocodeofethicsandconduct']"));
        }
        if (choice.equalsIgnoreCase("not accept")){
            click(driver, By.cssSelector("[for='sign_up_26']"));
            click(driver, By.cssSelector("[for='fanmembersignup_agreetocodeofethicsandconduct']"));
        }
    }

    @And("the user does not accepts all terms and conditions")
    public void theUserDoesNotAcceptsAllTermsAndConditions() {

        click(driver, By.cssSelector("[for='sign_up_26']"));
//        WebElement over18 = driver.findElement(By.cssSelector("[for='sign_up_26']"));
//        over18.click();
        click(driver, By.cssSelector("[for='fanmembersignup_agreetocodeofethicsandconduct']"));
//        WebElement ethicsAndConducts = driver.findElement(By.cssSelector("[for='fanmembersignup_agreetocodeofethicsandconduct']"));
//        ethicsAndConducts.click();
    }

    @Then("the user gets the warning for {string} with message {string}")
    public void theUserGetsTheWarningForWithMessage(String field, String text) {
        String expected = text;

        WebElement message = driver.findElement(By.cssSelector("[generated='true']"));
        message.getText();
        String actual = message.getText();
        System.out.println(actual);

//        if (field.equals("lastname")) {
//            actual = driver.findElement(By.cssSelector("[data-valmsg-for='Surname']")).getText();
//        } else if (field.equals("password")) {
//            actual = driver.findElement(By.cssSelector("[data-valmsg-for='ConfirmPassword']")).getText();
//        } else if (field.equals("termsAndCondition")) {
//            actual = driver.findElement(By.cssSelector("[data-valmsg-for='TermsAccept']")).getText();
//        }

        assertEquals(expected, actual);
    }

    @After
    public void tearDown() {
        driver.quit();
    }


private static void click(WebDriver driver, By by) {
    WebElement element = new WebDriverWait(driver, Duration.ofSeconds(10)).
            until(ExpectedConditions.elementToBeClickable(by));
    element.click();

}


}

