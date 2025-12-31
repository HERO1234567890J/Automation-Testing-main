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
import static utilities.GeneralHelper.*;

public class Home {
    public static WebDriver driver;
    public static SoftAssert soft = new SoftAssert();
    public static WebDriverWait wait;

    @BeforeClass
    public static void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @BeforeMethod
    public void setupDriverAndOpenHomePage() {
        if (driver == null) {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        }
        driver.get(homeLink);
        try {
            wait.until(ExpectedConditions.urlToBe(homeLink));
            wait.until(ExpectedConditions.presenceOfElementLocated(homeButton));
        } catch (Exception e) {
            soft.fail("Homepage failed to load: " + e.getMessage());
        } finally {
            soft.assertAll();
        }
    }

    @Test(priority = 1)
    public void verifyNavigateToHomepage() {
        // Expected Result: The Home page loads
        try {
            soft.assertEquals(driver.getCurrentUrl(), homeLink, "Homepage didn't load correctly");
        } catch (Exception e) {
            soft.fail("Homepage verification failed: " + e.getMessage());
        } finally {
            soft.assertAll();
        }
    }

    @Test(priority = 2)
    public void verifyNavigationBarFunctionally() {

        try {
            WebElement homeLinkElement = wait.until(ExpectedConditions.elementToBeClickable(homeButton));
            homeLinkElement.click();
            Thread.sleep(1000);
            soft.assertEquals(driver.getCurrentUrl(), homeLink, "Homepage didn't reload homepage");

            WebElement registerLinkElement = wait.until(ExpectedConditions.elementToBeClickable(registerButton));
            registerLinkElement.click();
            Thread.sleep(1000);
            soft.assertEquals(driver.getCurrentUrl(), registerLink, "Register link did not navigate to register page");

            driver.get(homeLink);
            wait.until(ExpectedConditions.urlToBe(homeLink));
            wait.until(ExpectedConditions.presenceOfElementLocated(homeButton));

            WebElement contactLinkElement = wait.until(ExpectedConditions.elementToBeClickable(contactButton));
            contactLinkElement.click();
            Thread.sleep(1000);
            soft.assertEquals(driver.getCurrentUrl(), contactLink, "Contact link did not navigate to contact page");

            driver.get(homeLink);
            wait.until(ExpectedConditions.urlToBe(homeLink));
            wait.until(ExpectedConditions.presenceOfElementLocated(homeButton));

            WebElement exploreProductButton = wait.until(ExpectedConditions.elementToBeClickable(exploreProductsButton));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", exploreProductButton);
            wait.until(ExpectedConditions.elementToBeClickable(exploreProductButton));
            exploreProductButton.click();
            WebElement productSectionElement = wait.until(ExpectedConditions.visibilityOfElementLocated(productsSection));
            soft.assertTrue(productSectionElement.isDisplayed(), "Explore product button did not scroll to products section");
        } catch (Exception e) {
            soft.fail("Navigation bar functionality failed: " + e.getMessage());
        } finally {
            soft.assertAll();
        }
    }

    @Test(priority = 3)
    public void verifyExploreButton() {
        // Expected Result: The page scrolls to the products section on the homepage
        try {
            WebElement exploreButtonElement = wait.until(ExpectedConditions.elementToBeClickable(exploreButton));
            if (exploreButtonElement == null) {
                soft.fail("Explore button not found");
            } else {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView(true);", exploreButtonElement);
                wait.until(ExpectedConditions.elementToBeClickable(exploreButtonElement));
                try {
                    exploreButtonElement.click();
                } catch (Exception e) {
                    js.executeScript("arguments[0].click();", exploreButtonElement);
                    System.out.println("Regular click failed, used JS click: " + e.getMessage());
                }

                WebElement productsSectionElement = wait.until(ExpectedConditions.visibilityOfElementLocated(productsSection));
                soft.assertTrue(productsSectionElement.isDisplayed(), "Explore button did not scroll to products section");
            }
        } catch (Exception e) {
            soft.fail("Explore button functionality failed: " + e.getMessage());
        } finally {
            soft.assertAll();
        }
    }

    @Test(priority = 4)
    public void verifyLearnMoreTurkishCoffeeButton() {
        // Expected Result: The button navigates to Turkish Coffee page
        try {
            WebElement learnMoreTurkishButton = wait.until(ExpectedConditions.elementToBeClickable(turkishButton));
            if (learnMoreTurkishButton == null) {
                soft.fail("Turkish Coffee button not found");
            } else {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView(true);", learnMoreTurkishButton);
                wait.until(ExpectedConditions.elementToBeClickable(learnMoreTurkishButton));
                try {
                    Thread.sleep(500);
                    learnMoreTurkishButton.click();
                } catch (Exception e) {
                    js.executeScript("arguments[0].click();", learnMoreTurkishButton);
                    System.out.println("Regular click failed for Turkish button, used JS click: " + e.getMessage());
                }

                Thread.sleep(1000);
                String actualUrl = driver.getCurrentUrl();
                soft.assertEquals(actualUrl, turkishLink, "Learn More Turkish Coffee Button did not navigate to Turkish Coffee page. Actual URL: " + actualUrl);
            }
        } catch (Exception e) {
            soft.fail("Turkish Coffee button functionality failed: " + e.getMessage());
        } finally {
            soft.assertAll();
        }
    }

    @Test(priority = 5)
    public void verifyLearnMoreFrenchCoffeeButton() {
        // Expected Result: The button navigates to the French Coffee page
        try {
            WebElement learnMoreFrenchButton = wait.until(ExpectedConditions.elementToBeClickable(frenchButton));
            if (learnMoreFrenchButton == null) {
                soft.fail("French Coffee button not found");
            } else {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView(true);", learnMoreFrenchButton);
                wait.until(ExpectedConditions.elementToBeClickable(learnMoreFrenchButton));
                try {
                    Thread.sleep(500);
                    learnMoreFrenchButton.click();
                } catch (Exception e) {
                    js.executeScript("arguments[0].click();", learnMoreFrenchButton);
                    System.out.println("Regular click failed for French button, used JS click: " + e.getMessage());
                }

                Thread.sleep(1000);
                String actualUrl = driver.getCurrentUrl();
                soft.assertEquals(actualUrl, frenchLink, "Learn More French Coffee Button did not navigate to French Coffee page. Actual URL: " + actualUrl);
            }
        } catch (Exception e) {
            soft.fail("French Coffee button functionality failed: " + e.getMessage());
        } finally {
            soft.assertAll();
        }
    }

    @Test(priority = 6)
    public void verifyLearnMoreEspressoCoffeeButton() {
        // Expected Result: The button navigates to the Espresso Coffee page
        try {
            WebElement learnMoreEspressoButton = wait.until(ExpectedConditions.elementToBeClickable(espressoButton));
            if (learnMoreEspressoButton == null) {
                soft.fail("Espresso Coffee button not found");
            } else {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView(true);", learnMoreEspressoButton);
                wait.until(ExpectedConditions.elementToBeClickable(learnMoreEspressoButton));
                try {
                    Thread.sleep(500);
                    learnMoreEspressoButton.click();
                } catch (Exception e) {
                    js.executeScript("arguments[0].click();", learnMoreEspressoButton);
                    System.out.println("Regular click failed for Espresso button, used JS click: " + e.getMessage());
                }

                Thread.sleep(1000);
                String actualUrl = driver.getCurrentUrl();
                soft.assertEquals(actualUrl, espressoLink, "Learn More Espresso Coffee Button did not navigate to Espresso Coffee page. Actual URL: " + actualUrl);
            }
        } catch (Exception e) {
            soft.fail("Espresso Coffee button functionality failed: " + e.getMessage());
        } finally {
            soft.assertAll();
        }
    }

    @Test(priority = 7)
    public void verifyLearnMoreArabicCoffeeButton() {
        // Expected Result: The button navigates to the Arabic Coffee page
        try {
            WebElement learnMoreArabicButton = wait.until(ExpectedConditions.elementToBeClickable(arabicButton));
            if (learnMoreArabicButton == null) {
                soft.fail("Arabic Coffee button not found");
            } else {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView(true);", learnMoreArabicButton);
                wait.until(ExpectedConditions.elementToBeClickable(learnMoreArabicButton));
                try {
                    Thread.sleep(500);
                    learnMoreArabicButton.click();
                } catch (Exception e) {
                    js.executeScript("arguments[0].click();", learnMoreArabicButton);
                    System.out.println("Regular click failed for Arabic button, used JS click: " + e.getMessage());
                }

                Thread.sleep(1000);
                String actualUrl = driver.getCurrentUrl();
                soft.assertEquals(actualUrl, arabicLink, "Learn More Arabic Coffee Button did not navigate to Arabic Coffee page. Actual URL: " + actualUrl);
            }
        } catch (Exception e) {
            soft.fail("Arabic Coffee button functionality failed: " + e.getMessage());
        } finally {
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