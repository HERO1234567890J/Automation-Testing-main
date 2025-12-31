package tests;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.SkipException;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

import static constants.Elements.*;
import static constants.Links.*;

public class Turkish {
    public static WebDriver driver;
    public static SoftAssert soft;
    public static WebDriverWait wait;
    private boolean isPageLoadedSuccessfully = false;

    @BeforeClass
    public static void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @BeforeMethod
    public void setupDriverAndNavigateToTurkishPage() {
        if (driver == null) {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        }

        // Step 1: Open the Home page
        driver.get(homeLink);
        try {
            wait.until(ExpectedConditions.urlToBe(homeLink));
            System.out.println("Successfully loaded Home page: " + driver.getCurrentUrl());
        } catch (Exception e) {
            System.out.println("Failed to load Home page: " + e.getMessage());
            throw new SkipException("Skipping test because Home page failed to load: " + e.getMessage());
        }

        // Step 2: Scroll to the Products section
        try {
            WebElement productsSectionElement = wait.until(ExpectedConditions.visibilityOfElementLocated(productsSection));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'smooth'});", productsSectionElement);
            Thread.sleep(500);
            System.out.println("Scrolled to Products section on Home page.");
        } catch (Exception e) {
            System.out.println("Failed to scroll to Products section: " + e.getMessage());
            throw new SkipException("Skipping test because Products section could not be located: " + e.getMessage());
        }

        // Step 3: Locate and click the Learn More Turkish Coffee button
        try {
            WebElement learnMoreTurkishButton = wait.until(ExpectedConditions.elementToBeClickable(turkishButton));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'smooth'});", learnMoreTurkishButton);
            Thread.sleep(500);
            js.executeScript("arguments[0].click();", learnMoreTurkishButton);
            System.out.println("Clicked Learn More Turkish Coffee button.");
        } catch (Exception e) {
            System.out.println("Failed to click Learn More Turkish Coffee button: " + e.getMessage());
            throw new SkipException("Skipping test because Learn More Turkish Coffee button could not be clicked: " + e.getMessage());
        }

        soft = new SoftAssert();
    }

    @Test(priority = 1)
    public void verifyTurkishPageLoad() {
        try {
            wait.until(ExpectedConditions.urlToBe(turkishLink));
            System.out.println("Successfully loaded Turkish page: " + driver.getCurrentUrl());
            soft.assertEquals(driver.getCurrentUrl(), turkishLink, "Turkish page didn't load correctly");
            System.out.println("Verifying Turkish Page Load...");
            isPageLoadedSuccessfully = true;
        } catch (Exception e) {
            System.out.println("Failed to load Turkish page: " + e.getMessage());
            soft.assertTrue(false, "Failed to load Turkish page: " + e.getMessage());
            isPageLoadedSuccessfully = false;
        } finally {
            soft.assertAll();
            System.out.println("Turkish Page Load verification completed.");
        }
    }

    @Test(priority = 2, dependsOnMethods = "verifyTurkishPageLoad")
    public void verifyNavigationBarFunctionally() {
        if (!isPageLoadedSuccessfully) {
            throw new SkipException("Skipping test because Turkish Coffee page failed to load.");
        }

        WebElement homeLinkElement = null;
        try {
            homeLinkElement = wait.until(ExpectedConditions.elementToBeClickable(homeButtonTurkish));
            homeLinkElement.click();
            wait.until(ExpectedConditions.urlToBe(homeLink));
            soft.assertEquals(driver.getCurrentUrl(), homeLink, "Homepage didn't navigate to homepage");
        } catch (Exception e) {
            System.out.println("Failed to interact with Home link: " + e.getMessage());
            soft.assertTrue(false, "Failed to interact with Home link: " + e.getMessage());
        }

        driver.get(turkishLink);
        try {
            wait.until(ExpectedConditions.urlToBe(turkishLink));
        } catch (Exception e) {
            System.out.println("Failed to load Turkish page after Home navigation: " + e.getMessage());
            soft.assertTrue(false, "Failed to load Turkish page after Home navigation: " + e.getMessage());
        }

        WebElement registerLinkElement = null;
        try {
            registerLinkElement = wait.until(ExpectedConditions.elementToBeClickable(registerButtonTurkish));
            registerLinkElement.click();
            wait.until(ExpectedConditions.urlToBe(registerLink));
            soft.assertEquals(driver.getCurrentUrl(), registerLink, "Register link did not navigate to register page");
        } catch (Exception e) {
            System.out.println("Failed to interact with Register link: " + e.getMessage());
            soft.assertTrue(false, "Failed to interact with Register link: " + e.getMessage());
        }

        driver.get(turkishLink);
        try {
            wait.until(ExpectedConditions.urlToBe(turkishLink));
        } catch (Exception e) {
            System.out.println("Failed to load Turkish page after Register navigation: " + e.getMessage());
            soft.assertTrue(false, "Failed to load Turkish page after Register navigation: " + e.getMessage());
        }

        WebElement contactLinkElement = null;
        try {
            contactLinkElement = wait.until(ExpectedConditions.elementToBeClickable(contactButtonTurkish));
            contactLinkElement.click();
            wait.until(ExpectedConditions.urlToBe(contactLink));
            soft.assertEquals(driver.getCurrentUrl(), contactLink, "Contact link did not navigate to contact page");
        } catch (Exception e) {
            System.out.println("Failed to interact with Contact link: " + e.getMessage());
            soft.assertTrue(false, "Failed to interact with Contact link: " + e.getMessage());
        }

        soft.assertAll();
    }

    private void safeClick(WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'smooth'});", element);
            Thread.sleep(500);
            wait.until(ExpectedConditions.elementToBeClickable(element));
            js.executeScript("arguments[0].click();", element);
        } catch (Exception e) {
            System.out.println("Failed to click element: " + e.getMessage());
            soft.assertTrue(false, "Failed to click element: " + e.getMessage());
        }
    }

    @Test(priority = 3, dependsOnMethods = "verifyTurkishPageLoad")
    public void verifyContactUsButton() {
        if (!isPageLoadedSuccessfully) {
            throw new SkipException("Skipping test because Turkish Coffee page failed to load.");
        }

        WebElement contactUsButtonElement = null;
        try {
            contactUsButtonElement = wait.until(ExpectedConditions.visibilityOfElementLocated(contactUsButtonTurkish));
            safeClick(contactUsButtonElement);

            wait.until(ExpectedConditions.urlToBe(contactLink));
            soft.assertEquals(driver.getCurrentUrl(), contactLink, "Contact us button did not navigate to contact page");

            soft.assertTrue(driver.findElements(anyErrorMessage).size() == 0, "Contact form loaded with errors");
            soft.assertAll();
        } catch (Exception e) {
            System.out.println("Failed to verify Contact Us button: " + e.getMessage());
            soft.assertTrue(false, "Failed to verify Contact Us button: " + e.getMessage());
            soft.assertAll();
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}