package tests;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

import static constants.Elements.*;
import static constants.Links.*;
import static constants.Values.*;

public class Register {
    public static WebDriver driver;
    public static SoftAssert soft = new SoftAssert();
    public static WebDriverWait wait;

    @BeforeClass
    public static void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @BeforeMethod
    public void setupDriverAndOpenRegisterPage() {
        if (driver == null) {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        }
        driver.get(registerLink);
        try {
            wait.until(ExpectedConditions.urlToBe(registerLink));
            System.out.println("Successfully loaded register page: " + driver.getCurrentUrl());
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to load register page before test: " + e.getMessage());
        }
    }

    @Test(priority = 1)
    public void verifyRegisterPageLoad() {
        soft.assertEquals(driver.getCurrentUrl(), registerLink, "Register page didn't load correctly");

        WebElement firstNameFiledElement = null;
        WebElement lastNameFiledElement = null;
        WebElement emailFiledElement = null;
        WebElement passwordFiledElement = null;
        WebElement confirmPasswordFiledElement = null;
        WebElement registerSubmitButtonElement = null;
        WebElement alreadyRegisteredElement = null;

        try {
            firstNameFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameFiled));
            soft.assertTrue(firstNameFiledElement.isDisplayed(), "First Name field is not visible");
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find First Name field: " + e.getMessage());
        }

        try {
            lastNameFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameFiled));
            soft.assertTrue(lastNameFiledElement.isDisplayed(), "Last Name field is not visible");
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find Last Name field: " + e.getMessage());
        }

        try {
            emailFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailFiledRegister));
            soft.assertTrue(emailFiledElement.isDisplayed(), "Email field is not visible");
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find Email field: " + e.getMessage());
        }

        try {
            passwordFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordFiledRegister));
            soft.assertTrue(passwordFiledElement.isDisplayed(), "Password field is not visible");
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find Password field: " + e.getMessage());
        }

        try {
            confirmPasswordFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPasswordFiled));
            soft.assertTrue(confirmPasswordFiledElement.isDisplayed(), "Confirm Password field is not visible");
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find Confirm Password field: " + e.getMessage());
        }

        try {
            registerSubmitButtonElement = wait.until(ExpectedConditions.elementToBeClickable(registerSubmitButton));
            soft.assertTrue(registerSubmitButtonElement.isDisplayed(), "Register button is not visible");
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find Register button: " + e.getMessage());
        }

        try {
            alreadyRegisteredElement = wait.until(ExpectedConditions.elementToBeClickable(alreadyRegistered));
            soft.assertTrue(alreadyRegisteredElement.isDisplayed(), "Already Registered link is not visible");
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find Already Registered link: " + e.getMessage());
        }

        soft.assertAll();
    }

    @Test(priority = 2)
    public void verifyNavigationBarFunctionally() {
        WebElement homeLinkElement = null;
        try {
            homeLinkElement = wait.until(ExpectedConditions.elementToBeClickable(homeButtonRegister));
            homeLinkElement.click();
            Thread.sleep(1000);
            soft.assertEquals(driver.getCurrentUrl(), homeLink, "Homepage didn't navigate to homepage");
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to interact with Home link: " + e.getMessage());
        }

        driver.get(registerLink);
        try {
            wait.until(ExpectedConditions.urlToBe(registerLink));
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to load register page: " + e.getMessage());
        }

        WebElement registerLinkElement = null;
        try {
            registerLinkElement = wait.until(ExpectedConditions.elementToBeClickable(registerButtonRegister));
            registerLinkElement.click();
            Thread.sleep(1000);
            soft.assertEquals(driver.getCurrentUrl(), registerLink, "Register link did not reload the register page");
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to interact with Register link: " + e.getMessage());
        }

        driver.get(registerLink);
        try {
            wait.until(ExpectedConditions.urlToBe(registerLink));
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to load register page: " + e.getMessage());
        }

        WebElement contactLinkElement = null;
        try {
            contactLinkElement = wait.until(ExpectedConditions.elementToBeClickable(contactButtonRegister));
            contactLinkElement.click();
            Thread.sleep(1000);
            soft.assertEquals(driver.getCurrentUrl(), contactLink, "Contact link did not navigate to contact page");
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to interact with Contact link: " + e.getMessage());
        }

        soft.assertAll();
    }

    @Test(priority = 3)
    public void verifyFirstNameValidationInvalidInput() {
        WebElement lastNameFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameFiled));
        WebElement emailFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailFiledRegister));
        WebElement passwordFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordFiledRegister));
        WebElement confirmPasswordFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPasswordFiled));
        WebElement registerSubmitButtonElement = wait.until(ExpectedConditions.elementToBeClickable(registerSubmitButton));

        lastNameFiledElement.sendKeys(VALID_LAST_NAME);
        emailFiledElement.sendKeys(VALID_EMAIL);
        passwordFiledElement.sendKeys(VALID_PASSWORD);
        confirmPasswordFiledElement.sendKeys(VALID_PASSWORD);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", registerSubmitButtonElement);
        registerSubmitButtonElement.click();

        WebElement firstNameErrorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameError));
        soft.assertTrue(firstNameErrorElement.isDisplayed(), "First Name error message is not displayed");
        soft.assertEquals(firstNameErrorElement.getText(), FIRST_NAME_EMPTY_ERROR, "First Name error message is incorrect");

        WebElement firstNameFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameFiled));
        firstNameFiledElement.sendKeys(INVALID_NAME);
        js.executeScript("arguments[0].scrollIntoView(true);", registerSubmitButtonElement);
        registerSubmitButtonElement.click();

        soft.assertTrue(firstNameErrorElement.isDisplayed(), "First Name error message is not displayed for numbers");
        soft.assertEquals(firstNameErrorElement.getText(), FIRST_NAME_NUMBERS_ERROR, "First Name error message for numbers is incorrect");

        soft.assertEquals(driver.getCurrentUrl(), registerLink, "Form submitted unexpectedly");

        soft.assertAll();
    }

    @Test(priority = 4)
    public void verifyLastNameValidationInvalidInput() {
        WebElement firstNameFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameFiled));
        WebElement emailFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailFiledRegister));
        WebElement passwordFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordFiledRegister));
        WebElement confirmPasswordFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPasswordFiled));
        WebElement registerSubmitButtonElement = wait.until(ExpectedConditions.elementToBeClickable(registerSubmitButton));

        firstNameFiledElement.sendKeys(VALID_FIRST_NAME);
        emailFiledElement.sendKeys(VALID_EMAIL);
        passwordFiledElement.sendKeys(VALID_PASSWORD);
        confirmPasswordFiledElement.sendKeys(VALID_PASSWORD);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", registerSubmitButtonElement);
        registerSubmitButtonElement.click();

        WebElement lastNameErrorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameError));
        soft.assertTrue(lastNameErrorElement.isDisplayed(), "Last Name error message is not displayed");
        soft.assertEquals(lastNameErrorElement.getText(), LAST_NAME_EMPTY_ERROR, "Last Name error message is incorrect");

        WebElement lastNameFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameFiled));
        lastNameFiledElement.sendKeys(INVALID_NAME);
        js.executeScript("arguments[0].scrollIntoView(true);", registerSubmitButtonElement);
        registerSubmitButtonElement.click();

        soft.assertTrue(lastNameErrorElement.isDisplayed(), "Last Name error message is not displayed for numbers");
        soft.assertEquals(lastNameErrorElement.getText(), LAST_NAME_NUMBERS_ERROR, "Last Name error message for numbers is incorrect");

        soft.assertEquals(driver.getCurrentUrl(), registerLink, "Last submitted unexpectedly");

        soft.assertAll();
    }

    @Test(priority = 5)
    public void verifyEmailValidationInvalidInput() {
        WebElement firstNameFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameFiled));
        WebElement lastNameFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameFiled));
        WebElement passwordFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordFiledRegister));
        WebElement confirmPasswordFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPasswordFiled));
        WebElement registerSubmitButtonElement = wait.until(ExpectedConditions.elementToBeClickable(registerSubmitButton));

        firstNameFiledElement.sendKeys(VALID_FIRST_NAME);
        lastNameFiledElement.sendKeys(VALID_LAST_NAME);
        passwordFiledElement.sendKeys(VALID_PASSWORD);
        confirmPasswordFiledElement.sendKeys(VALID_PASSWORD);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", registerSubmitButtonElement);
        registerSubmitButtonElement.click();

        WebElement emailErrorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailErrorRegister));
        soft.assertTrue(emailErrorElement.isDisplayed(), "Email error message is not displayed");
        soft.assertEquals(emailErrorElement.getText(), EMAIL_EMPTY_ERROR_REGISTER, "Email error message is incorrect");

        WebElement emailFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailFiledRegister));
        emailFiledElement.sendKeys(INVALID_EMAIL);
        js.executeScript("arguments[0].scrollIntoView(true);", registerSubmitButtonElement);
        registerSubmitButtonElement.click();

        soft.assertTrue(emailErrorElement.isDisplayed(), "Email error message is not displayed for invalid format");
        soft.assertEquals(emailErrorElement.getText(), EMAIL_INVALID_ERROR_REGISTER, "Email error message for invalid format is incorrect");

        soft.assertEquals(driver.getCurrentUrl(), registerLink, "Last submitted unexpectedly");

        soft.assertAll();
    }

    @Test(priority = 6)
    public void verifyPasswordValidationInvalidInput() {
        WebElement firstNameFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameFiled));
        WebElement lastNameFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameFiled));
        WebElement emailFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailFiledRegister));
        WebElement confirmPasswordFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPasswordFiled));
        WebElement registerSubmitButtonElement = wait.until(ExpectedConditions.elementToBeClickable(registerSubmitButton));

        firstNameFiledElement.sendKeys(VALID_FIRST_NAME);
        lastNameFiledElement.sendKeys(VALID_LAST_NAME);
        emailFiledElement.sendKeys(VALID_EMAIL);
        confirmPasswordFiledElement.sendKeys(VALID_PASSWORD);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", registerSubmitButtonElement);
        registerSubmitButtonElement.click();

        WebElement passwordErrorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordErrorRegister));
        soft.assertTrue(passwordErrorElement.isDisplayed(), "Password error message is not displayed");
        soft.assertEquals(passwordErrorElement.getText(), PASSWORD_EMPTY_ERROR_REGISTER, "Password error message is incorrect");

        WebElement passwordFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordFiledRegister));
        passwordFiledElement.sendKeys(SHORT_PASSWORD);
        confirmPasswordFiledElement.clear();
        confirmPasswordFiledElement.sendKeys(SHORT_PASSWORD);
        js.executeScript("arguments[0].scrollIntoView(true);", registerSubmitButtonElement);
        registerSubmitButtonElement.click();

        soft.assertTrue(passwordErrorElement.isDisplayed(), "password error message is not displayed for short password");
        soft.assertEquals(passwordErrorElement.getText(), PASSWORD_SHORT_ERROR, "Password error message for short password is incorrect");

        passwordFiledElement.clear();
        passwordFiledElement.sendKeys(PASSWORD_WITHOUT_SPECIAL);
        confirmPasswordFiledElement.clear();
        confirmPasswordFiledElement.sendKeys(PASSWORD_WITHOUT_SPECIAL);
        js.executeScript("arguments[0].scrollIntoView(true);", registerSubmitButtonElement);
        registerSubmitButtonElement.click();

        soft.assertTrue(passwordErrorElement.isDisplayed(), "Password error message is not displayed for missing uppercase/special character is incorrect");
        soft.assertEquals(passwordErrorElement.getText(), PASSWORD_FORMAT_ERROR, "Password error message for missing uppercase/special character is incorrect");

        soft.assertAll();
    }

    @Test(priority = 7)
    public void verifyConfirmPasswordValidationInvalidInput() {
        WebElement firstNameFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameFiled));
        WebElement lastNameFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameFiled));
        WebElement emailFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailFiledRegister));
        WebElement passwordFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordFiledRegister));
        WebElement registerSubmitButtonElement = wait.until(ExpectedConditions.elementToBeClickable(registerSubmitButton));

        firstNameFiledElement.sendKeys(VALID_FIRST_NAME);
        lastNameFiledElement.sendKeys(VALID_LAST_NAME);
        emailFiledElement.sendKeys(VALID_EMAIL);
        passwordFiledElement.sendKeys(VALID_PASSWORD);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", registerSubmitButtonElement);
        registerSubmitButtonElement.click();

        WebElement confirmPasswordErrorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPasswordError));
        soft.assertTrue(confirmPasswordErrorElement.isDisplayed(), "Confirm Password error message is not displayed");
        soft.assertEquals(confirmPasswordErrorElement.getText(), CONFIRM_PASSWORD_EMPTY_ERROR, "Confirm Password error message is incorrect");

        WebElement confirmPasswordFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPasswordFiled));
        confirmPasswordFiledElement.sendKeys(PASSWORD_WITHOUT_SPECIAL);
        js.executeScript("arguments[0].scrollIntoView(true);", registerSubmitButtonElement);
        registerSubmitButtonElement.click();

        soft.assertTrue(confirmPasswordErrorElement.isDisplayed(), "password error message is not displayed for mismatch");
        soft.assertEquals(confirmPasswordErrorElement.getText(), CONFIRM_PASSWORD_MISMATCH_ERROR, "Confirm Password error message for mismatch is incorrect");

        soft.assertEquals(driver.getCurrentUrl(), registerLink, "Form submitted unexpectedly");

        soft.assertAll();
    }

    @Test(priority = 8)
    public void verifyValidRegistration() {
        WebElement firstNameFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameFiled));
        WebElement lastNameFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameFiled));
        WebElement emailFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailFiledRegister));
        WebElement passwordFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordFiledRegister));
        WebElement confirmPasswordFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPasswordFiled));
        WebElement registerSubmitButtonElement = wait.until(ExpectedConditions.elementToBeClickable(registerSubmitButton));

        firstNameFiledElement.sendKeys(VALID_FIRST_NAME);
        lastNameFiledElement.sendKeys(VALID_LAST_NAME);
        emailFiledElement.sendKeys(VALID_EMAIL);
        passwordFiledElement.sendKeys(VALID_PASSWORD);
        confirmPasswordFiledElement.sendKeys(VALID_PASSWORD);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", registerSubmitButtonElement);
        registerSubmitButtonElement.click();

        try {
            wait.until(ExpectedConditions.urlToBe(loginLink));
            soft.assertEquals(driver.getCurrentUrl(), loginLink, "Form did not submit successfully. Actual URL: " + driver.getCurrentUrl());
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to perform valid registration test: " + e.getMessage());
        }

        soft.assertTrue(driver.findElements(anyErrorMessage).size() == 0, "Errors are shown after successful submission");

        soft.assertAll();
    }

    @Test(priority = 9)
    public void verifyAlreadyRegisteredLink() {
        WebElement alreadyRegisteredElement = null;
        try {
            // Step 1: Locate the Already Registered link
            System.out.println("Locating Already Registered link...");
            alreadyRegisteredElement = wait.until(ExpectedConditions.elementToBeClickable(alreadyRegistered));
            System.out.println("Already Registered link found: " + alreadyRegisteredElement.getText());

            // Step 2: Scroll to the link
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", alreadyRegisteredElement);
            System.out.println("Scrolled to Already Registered link");

            // Step 3: Get the href attribute to verify the link destination
            String linkHref = alreadyRegisteredElement.getAttribute("href");
            System.out.println("Already Registered link href: " + linkHref);
            System.out.println("Expected login link: " + loginLink);
            soft.assertTrue(linkHref.contains("login.html"), "Already Registered link href does not point to login page. Found: " + linkHref);

            // Step 4: Click the link using JavascriptExecutor to bypass any JavaScript events
            System.out.println("Clicking Already Registered link using JavascriptExecutor...");
            js.executeScript("arguments[0].click();", alreadyRegisteredElement);
            System.out.println("Clicked Already Registered link");

            // Step 5: Wait for the URL to change to loginLink (increase wait time)
            System.out.println("Waiting for URL to change to: " + loginLink);
            WebDriverWait longerWait = new WebDriverWait(driver, Duration.ofSeconds(15));
            longerWait.until(ExpectedConditions.urlToBe(loginLink));
            System.out.println("Current URL after click: " + driver.getCurrentUrl());
            soft.assertEquals(driver.getCurrentUrl(), loginLink, "Already Registered link did not navigate to login section. Current URL: " + driver.getCurrentUrl());

            // Step 6: Check for any error messages
            soft.assertTrue(driver.findElements(anyErrorMessage).size() == 0, "Login section loaded with error");
        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            System.out.println("Current URL when exception occurred: " + driver.getCurrentUrl());
            soft.assertTrue(false, "Failed to perform Already Registered link test: " + e.getMessage());
        }

        soft.assertAll();
    }

    @Test(priority = 10)
    public void verifyRegisterButton() {
        WebElement firstNameFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameFiled));
        WebElement lastNameFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameFiled));
        WebElement emailFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailFiledRegister));
        WebElement passwordFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordFiledRegister));
        WebElement confirmPasswordFiledElement = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPasswordFiled));
        WebElement registerSubmitButtonElement = wait.until(ExpectedConditions.elementToBeClickable(registerSubmitButton));

        firstNameFiledElement.sendKeys(VALID_FIRST_NAME);
        lastNameFiledElement.sendKeys(VALID_LAST_NAME);
        emailFiledElement.sendKeys(VALID_EMAIL);
        passwordFiledElement.sendKeys(VALID_PASSWORD);
        confirmPasswordFiledElement.sendKeys(VALID_PASSWORD);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", registerSubmitButtonElement);
        registerSubmitButtonElement.click();

        try {
            wait.until(ExpectedConditions.urlToBe(loginLink));
            soft.assertEquals(driver.getCurrentUrl(), loginLink, "Form did not submit successfully. Actual URL: " + driver.getCurrentUrl());
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to perform register button test: " + e.getMessage());
        }

        soft.assertTrue(driver.findElements(anyErrorMessage).size() == 0, "Errors are shown after successful submission");

        soft.assertAll();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}