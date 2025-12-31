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

public class Login {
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
    public void setupDriverAndOpenLoginPage() {
        if (driver == null) {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        }
        driver.get(loginLink);
        try {
            wait.until(ExpectedConditions.urlToBe(loginLink));
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to load login page before test: " + e.getMessage());
        }
    }

    @Test(priority = 1)
    public void verifyLoginPageLoad() {
        soft.assertEquals(driver.getCurrentUrl(), loginLink, "Login section didn't load correctly");

        WebElement emailFieldElement = null;
        WebElement passwordFieldElement = null;
        WebElement loginButtonElement = null;
        WebElement dontHaveAccountLinkElement = null;

        try {
            emailFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailFiledLogin));
            soft.assertTrue(emailFieldElement.isDisplayed(), "Email field is not visible");
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find email field: " + e.getMessage());
        }

        try {
            passwordFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordFiledLogin));
            soft.assertTrue(passwordFieldElement.isDisplayed(), "Password field is not visible");
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find password field: " + e.getMessage());
        }

        try {
            loginButtonElement = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
            soft.assertTrue(loginButtonElement.isDisplayed(), "Login button is not visible");
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find login button: " + e.getMessage());
        }

        try {
            dontHaveAccountLinkElement = wait.until(ExpectedConditions.elementToBeClickable(dontHaveAccountLink));
            soft.assertTrue(dontHaveAccountLinkElement.isDisplayed(), "I don't have an account link is not visible");
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find I don't have an account link: " + e.getMessage());
        }

        soft.assertAll();
    }

    @Test(priority = 2)
    public void verifyNavigationBarFunctionally() {
        // الـ Home link
        WebElement homeLinkElement = null;
        try {
            homeLinkElement = wait.until(ExpectedConditions.elementToBeClickable(homeButtonLogin));
            homeLinkElement.click();
            Thread.sleep(1000);
            soft.assertEquals(driver.getCurrentUrl(), homeLink, "Homepage didn't navigate to homepage");
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to interact with Home link: " + e.getMessage());
        }

        // الـ Register link
        driver.get(loginLink);
        try {
            wait.until(ExpectedConditions.urlToBe(loginLink));
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to load login page: " + e.getMessage());
        }

        WebElement registerLinkElement = null;
        try {
            registerLinkElement = wait.until(ExpectedConditions.elementToBeClickable(registerButtonLogin));
            registerLinkElement.click();
            Thread.sleep(1000);
            soft.assertEquals(driver.getCurrentUrl(), registerLink, "Register link did not navigate to register page");
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to interact with Register link: " + e.getMessage());
        }

        // الـ Contact link
        driver.get(loginLink);
        try {
            wait.until(ExpectedConditions.urlToBe(loginLink));
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to load login page: " + e.getMessage());
        }

        WebElement contactLinkElement = null;
        try {
            contactLinkElement = wait.until(ExpectedConditions.elementToBeClickable(contactButtonLogin));
            contactLinkElement.click();
            Thread.sleep(1000);
            soft.assertEquals(driver.getCurrentUrl(), contactLink, "Contact link did not navigate to contact page");
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to interact with Contact link: " + e.getMessage());
        }

        soft.assertAll();
    }

    @Test(priority = 3)
    public void verifyEmailValidationInvalidInput() {
        WebElement passwordFieldElement = null;
        WebElement loginButtonElement = null;
        WebElement emailFieldElement = null;

        try {
            passwordFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordFiledLogin));
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find password field: " + e.getMessage());
        }

        try {
            loginButtonElement = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find login button: " + e.getMessage());
        }

        try {
            emailFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailFiledLogin));
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find email field: " + e.getMessage());
        }

        if (passwordFieldElement != null && loginButtonElement != null && emailFieldElement != null) {
            try {
                passwordFieldElement.sendKeys(VALID_PASSWORD);
                emailFieldElement.clear();
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView(true);", loginButtonElement);
                loginButtonElement.click();

                Thread.sleep(1000);
                soft.assertEquals(emailFieldElement.getAttribute("value"), "", "Email field was not cleared after empty input");
                soft.assertEquals(driver.getCurrentUrl(), loginLink, "Form submitted unexpectedly with empty email");

                emailFieldElement.clear();
                emailFieldElement.sendKeys("Unregistered@example.com");
                js.executeScript("arguments[0].scrollIntoView(true);", loginButtonElement);
                loginButtonElement.click();

                Thread.sleep(1000);
                soft.assertEquals(emailFieldElement.getAttribute("value"), "", "Email field was not cleared after unregistered email");
                soft.assertEquals(driver.getCurrentUrl(), loginLink, "Form submitted unexpectedly with unregistered email");
            } catch (Exception e) {
                soft.assertTrue(false, "Failed to perform email validation test: " + e.getMessage());
            }
        }

        soft.assertAll();
    }

    @Test(priority = 4)
    public void verifyPasswordValidationInvalidInput() {
        WebElement loginButtonElement = null;
        WebElement emailFieldElement = null;
        WebElement passwordFieldElement = null;

        try {
            loginButtonElement = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find login button: " + e.getMessage());
        }

        try {
            emailFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailFiledLogin));
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find email field: " + e.getMessage());
        }

        try {
            passwordFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordFiledLogin));
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find password field: " + e.getMessage());
        }

        if (loginButtonElement != null && emailFieldElement != null && passwordFieldElement != null) {
            try {
                emailFieldElement.sendKeys(VALID_EMAIL);
                passwordFieldElement.clear();
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView(true);", loginButtonElement);
                loginButtonElement.click();

                Thread.sleep(1000);
                soft.assertEquals(passwordFieldElement.getAttribute("value"), "", "Password field was not cleared after empty input");
                soft.assertEquals(driver.getCurrentUrl(), loginLink, "Form submitted unexpectedly with empty password");

                passwordFieldElement.clear();
                passwordFieldElement.sendKeys("WrongPass");
                js.executeScript("arguments[0].scrollIntoView(true);", loginButtonElement);
                loginButtonElement.click();

                Thread.sleep(1000);
                soft.assertEquals(passwordFieldElement.getAttribute("value"), "", "Password field was not cleared after wrong password");
                soft.assertEquals(driver.getCurrentUrl(), loginLink, "Form submitted unexpectedly with wrong password");
            } catch (Exception e) {
                soft.assertTrue(false, "Failed to perform password validation test: " + e.getMessage());
            }
        }

        soft.assertAll();
    }

    @Test(priority = 5)
    public void verifyValidLogin() {
        WebElement emailFieldElement = null;
        WebElement passwordFieldElement = null;
        WebElement loginButtonElement = null;

        try {
            emailFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailFiledLogin));
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find email field: " + e.getMessage());
        }

        try {
            passwordFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordFiledLogin));
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find password field: " + e.getMessage());
        }

        try {
            loginButtonElement = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find login button: " + e.getMessage());
        }

        if (emailFieldElement != null && passwordFieldElement != null && loginButtonElement != null) {
            try {
                emailFieldElement.sendKeys(VALID_EMAIL);
                passwordFieldElement.sendKeys(VALID_PASSWORD);
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView(true);", loginButtonElement);
                loginButtonElement.click();

                Thread.sleep(1000);
                String actualUrl = driver.getCurrentUrl();
                soft.assertEquals(actualUrl, homeLink, "Form did not submit successfully. Actual URL: " + actualUrl);
            } catch (Exception e) {
                soft.assertTrue(false, "Failed to perform valid login test: " + e.getMessage());
            }
        }

        soft.assertAll();
    }

    @Test(priority = 6)
    public void verifyDontHaveAccountLink() {
        WebElement dontHaveAccountLinkElement = null;

        try {
            dontHaveAccountLinkElement = wait.until(ExpectedConditions.elementToBeClickable(dontHaveAccountLink));
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find I don't have an account link: " + e.getMessage());
        }

        if (dontHaveAccountLinkElement != null) {
            try {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView(true);", dontHaveAccountLinkElement);
                dontHaveAccountLinkElement.click();

                Thread.sleep(1000);
                String actualUrl = driver.getCurrentUrl();
                soft.assertEquals(actualUrl, registerLink, "I Don't Have an Account link did not navigate to Register section. Actual URL: " + actualUrl);

                soft.assertTrue(driver.findElements(anyErrorMessage).size() == 0, "Register section loaded with errors");
            } catch (Exception e) {
                soft.assertTrue(false, "Failed to perform I don't have an account link test: " + e.getMessage());
            }
        }

        soft.assertAll();
    }

    @Test(priority = 7)
    public void verifyLoginButton() {
        WebElement emailFieldElement = null;
        WebElement passwordFieldElement = null;
        WebElement loginButtonElement = null;

        try {
            emailFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailFiledLogin));
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find email field: " + e.getMessage());
        }

        try {
            passwordFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordFiledLogin));
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find password field: " + e.getMessage());
        }

        try {
            loginButtonElement = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to find login button: " + e.getMessage());
        }

        if (emailFieldElement != null && passwordFieldElement != null && loginButtonElement != null) {
            try {
                emailFieldElement.sendKeys(VALID_EMAIL);
                passwordFieldElement.sendKeys(VALID_PASSWORD);
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView(true);", loginButtonElement);
                loginButtonElement.click();

                Thread.sleep(1000);
                String actualUrl = driver.getCurrentUrl();
                soft.assertEquals(actualUrl, homeLink, "Login button did not submit the form successfully. Actual URL: " + actualUrl);
            } catch (Exception e) {
                soft.assertTrue(false, "Failed to perform login button test: " + e.getMessage());
            }
        }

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