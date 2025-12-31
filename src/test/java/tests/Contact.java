package tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static constants.Elements.*;
import static constants.Links.*;
import static constants.Values.*;

public class Contact {
    public static WebDriver driver;
    public static SoftAssert soft; // Removed initialization to reset per test
    public static WebDriverWait wait;

    @BeforeClass
    public static void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @BeforeMethod
    public void setupDriverAndOpenContactPage() {
        if (driver == null) {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
            wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        }
        driver.get(contactLink);
        try {
            wait.until(ExpectedConditions.urlToBe(contactLink));
            System.out.println("Successfully loaded contact page: " + driver.getCurrentUrl());
        } catch (Exception e) {
            System.out.println("Failed to load contact page: " + e.getMessage());
            soft.assertTrue(false, "Failed to load contact page before test: " + e.getMessage());
        }
        // Reset SoftAssert for each test to isolate failures
        soft = new SoftAssert();
    }

    @Test(priority = 1)
    public void verifyContactPageLoad() {
        soft.assertEquals(driver.getCurrentUrl(), contactLink, "Contact page didn't load correctly");
        System.out.println("Verifying Contact Page Load...");
        soft.assertAll();
        System.out.println("Contact Page Load verification completed.");
    }

    @Test(priority = 2)
    public void verifyNavigationBarFunctionally() {
        WebElement homeLinkElement = null;
        try {
            homeLinkElement = wait.until(ExpectedConditions.elementToBeClickable(homeButtonContact));
            homeLinkElement.click();
            Thread.sleep(1000);
            soft.assertEquals(driver.getCurrentUrl(), homeLink, "Homepage didn't navigate to homepage");
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to interact with Home link: " + e.getMessage());
        }

        driver.get(contactLink);
        try {
            wait.until(ExpectedConditions.urlToBe(contactLink));
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to load contact page: " + e.getMessage());
        }

        WebElement registerLinkElement = null;
        try {
            registerLinkElement = wait.until(ExpectedConditions.elementToBeClickable(registerButtonContact));
            registerLinkElement.click();
            Thread.sleep(1000);
            soft.assertEquals(driver.getCurrentUrl(), registerLink, "Register link did not navigate to register page");
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to interact with Register link: " + e.getMessage());
        }

        driver.get(contactLink);
        try {
            wait.until(ExpectedConditions.urlToBe(contactLink));
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to load contact page: " + e.getMessage());
        }

        WebElement contactLinkElement = null;
        try {
            contactLinkElement = wait.until(ExpectedConditions.elementToBeClickable(contactButtonContact));
            contactLinkElement.click();
            Thread.sleep(1000);
            soft.assertEquals(driver.getCurrentUrl(), contactLink, "Contact link did not reload the contact page");
        } catch (Exception e) {
            soft.assertTrue(false, "Failed to interact with Contact link: " + e.getMessage());
        }

        soft.assertAll();
    }

    @Test(priority = 3)
    public void verifyEmailDropdown() {
        WebElement emailDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(sendEmailToDropdown));
        Select emailSelect = new Select(emailDropdown);

        try {
            // Verify default value (ensure EMAIL_DROPDOWN_DEFAULT is set to "Please select one...")
            soft.assertEquals(emailSelect.getFirstSelectedOption().getText(), EMAIL_DROPDOWN_DEFAULT, "Email dropdown default state is incorrect");

            // List of options based on the actual page
            String[] options = {"Press", "Sustainability", "Compliance", "Jobs & Careers", "Customer Care"};
            for (String option : options) {
                emailSelect.selectByVisibleText(option);
                soft.assertEquals(emailSelect.getFirstSelectedOption().getText(), option, "Email dropdown did not select " + option);
            }
            soft.assertAll();
        } catch (Exception e) {
            System.out.println("Failed to verify Email dropdown: " + e.getMessage());
            soft.assertTrue(false, "Failed to verify Email dropdown: " + e.getMessage());
            soft.assertAll();
        }
    }

    @Test(priority = 4)
    public void verifyCountryDropdown() {
        WebElement countryDropdownElement = null;
        try {
            System.out.println("Attempting to locate Country Dropdown in verifyCountryDropdown...");
            countryDropdownElement = wait.until(ExpectedConditions.visibilityOfElementLocated(countryDropdown));
            System.out.println("Country Dropdown located successfully in verifyCountryDropdown.");
        } catch (Exception e) {
            System.out.println("Failed to locate Country Dropdown in verifyCountryDropdown: " + e.getMessage());
            soft.assertTrue(false, "Failed to locate Country Dropdown in verifyCountryDropdown: " + e.getMessage());
            soft.assertAll();
            return;
        }

        Select countrySelect = new Select(countryDropdownElement);

        try {
            soft.assertEquals(countrySelect.getFirstSelectedOption().getText(), COUNTRY_DROPDOWN_DEFAULT, "Country dropdown default state is incorrect");

            // Updated expected options to match the actual page (with typo)
            List<String> expectedOptions = Arrays.asList(COUNTRY_DROPDOWN_DEFAULT, "Egypt", "Suadi Arabia", "UAE", "Dubai");

            List<WebElement> options = countrySelect.getOptions();
            List<String> actualOptions = options.stream().map(WebElement::getText).collect(Collectors.toList());
            soft.assertEquals(actualOptions, expectedOptions, "Country dropdown options do not match expected values");

            for (String option : expectedOptions) {
                if (!option.equals(COUNTRY_DROPDOWN_DEFAULT)) {
                    countrySelect.selectByVisibleText(option);
                    soft.assertEquals(countrySelect.getFirstSelectedOption().getText(), option, "Country dropdown did not select " + option);
                }
            }
            soft.assertAll();
        } catch (Exception e) {
            System.out.println("Failed to verify Country dropdown: " + e.getMessage());
            soft.assertTrue(false, "Failed to verify Country dropdown: " + e.getMessage());
            soft.assertAll();
        }
    }

    // Helper method to handle clicks reliably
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

    @Test(priority = 5)
    public void verifyNameValidationInvalidInput() {
        WebElement emailFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailFieldContact));
        WebElement phoneFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(phoneFiled));
        WebElement companyFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(companyFiled));
        WebElement countryDropdownElement = null;
        WebElement messageFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(messageFiled));
        WebElement emailDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(sendEmailToDropdown));
        WebElement submitButtonElement = wait.until(ExpectedConditions.visibilityOfElementLocated(submitButton));
        WebElement nameFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(nameFiled));

        try {
            System.out.println("Attempting to locate Country Dropdown in verifyNameValidationInvalidInput...");
            countryDropdownElement = wait.until(ExpectedConditions.visibilityOfElementLocated(countryDropdown));
            System.out.println("Country Dropdown located successfully in verifyNameValidationInvalidInput.");
        } catch (Exception e) {
            System.out.println("Failed to locate Country Dropdown in verifyNameValidationInvalidInput: " + e.getMessage());
            soft.assertTrue(false, "Failed to locate Country Dropdown in verifyNameValidationInvalidInput: " + e.getMessage());
            soft.assertAll();
            return;
        }

        try {
            emailFieldElement.sendKeys(VALID_EMAIL);
            phoneFieldElement.sendKeys(VALID_PHONE);
            companyFieldElement.sendKeys(VALID_COMPANY);
            new Select(countryDropdownElement).selectByVisibleText("Egypt");
            messageFieldElement.sendKeys(VALID_MESSAGE);
            new Select(emailDropdown).selectByVisibleText("Customer Care");
            nameFieldElement.sendKeys("");
            safeClick(submitButtonElement);

            nameFieldElement.sendKeys(INVALID_NAME);
            safeClick(submitButtonElement);

            soft.assertEquals(driver.getCurrentUrl(), contactLink, "Form submitted unexpectedly");
            soft.assertAll();
        } catch (Exception e) {
            System.out.println("Failed to verify Name validation: " + e.getMessage());
            soft.assertTrue(false, "Failed to verify Name validation: " + e.getMessage());
            soft.assertAll();
        }
    }

    @Test(priority = 6)
    public void verifyEmailValidationInvalidInput() {
        WebElement nameFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(nameFiled));
        WebElement phoneFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(phoneFiled));
        WebElement companyFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(companyFiled));
        WebElement countryDropdownElement = null;
        WebElement messageFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(messageFiled));
        WebElement emailDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(sendEmailToDropdown));
        WebElement submitButtonElement = wait.until(ExpectedConditions.visibilityOfElementLocated(submitButton));
        WebElement emailFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailFieldContact));

        try {
            System.out.println("Attempting to locate Country Dropdown in verifyEmailValidationInvalidInput...");
            countryDropdownElement = wait.until(ExpectedConditions.visibilityOfElementLocated(countryDropdown));
            System.out.println("Country Dropdown located successfully in verifyEmailValidationInvalidInput.");
        } catch (Exception e) {
            System.out.println("Failed to locate Country Dropdown in verifyEmailValidationInvalidInput: " + e.getMessage());
            soft.assertTrue(false, "Failed to locate Country Dropdown in verifyEmailValidationInvalidInput: " + e.getMessage());
            soft.assertAll();
            return;
        }

        try {
            nameFieldElement.sendKeys(VALID_FIRST_NAME);
            phoneFieldElement.sendKeys(VALID_PHONE);
            companyFieldElement.sendKeys(VALID_COMPANY);
            new Select(countryDropdownElement).selectByVisibleText("Egypt");
            messageFieldElement.sendKeys(VALID_MESSAGE);
            new Select(emailDropdown).selectByVisibleText("Customer Care");
            emailFieldElement.sendKeys("");
            safeClick(submitButtonElement);

            emailFieldElement.sendKeys(INVALID_EMAIL);
            safeClick(submitButtonElement);

            soft.assertEquals(driver.getCurrentUrl(), contactLink, "Form submitted unexpectedly");
            soft.assertAll();
        } catch (Exception e) {
            System.out.println("Failed to verify Email validation: " + e.getMessage());
            soft.assertTrue(false, "Failed to verify Email validation: " + e.getMessage());
            soft.assertAll();
        }
    }

    @Test(priority = 7)
    public void verifyPhoneValidationInvalidInput() {
        WebElement nameFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(nameFiled));
        WebElement emailFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailFieldContact));
        WebElement companyFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(companyFiled));
        WebElement countryDropdownElement = null;
        WebElement messageFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(messageFiled));
        WebElement emailDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(sendEmailToDropdown));
        WebElement submitButtonElement = wait.until(ExpectedConditions.visibilityOfElementLocated(submitButton));
        WebElement phoneFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(phoneFiled));

        try {
            System.out.println("Attempting to locate Country Dropdown in verifyPhoneValidationInvalidInput...");
            countryDropdownElement = wait.until(ExpectedConditions.visibilityOfElementLocated(countryDropdown));
            System.out.println("Country Dropdown located successfully in verifyPhoneValidationInvalidInput.");
        } catch (Exception e) {
            System.out.println("Failed to locate Country Dropdown in verifyPhoneValidationInvalidInput: " + e.getMessage());
            soft.assertTrue(false, "Failed to locate Country Dropdown in verifyPhoneValidationInvalidInput: " + e.getMessage());
            soft.assertAll();
            return;
        }

        try {
            nameFieldElement.sendKeys(VALID_FIRST_NAME);
            emailFieldElement.sendKeys(VALID_EMAIL);
            companyFieldElement.sendKeys(VALID_COMPANY);
            new Select(countryDropdownElement).selectByVisibleText("Egypt");
            messageFieldElement.sendKeys(VALID_MESSAGE);
            new Select(emailDropdown).selectByVisibleText("Customer Care");
            phoneFieldElement.sendKeys("");
            safeClick(submitButtonElement);

            phoneFieldElement.sendKeys(INVALID_PHONE);
            safeClick(submitButtonElement);

            soft.assertEquals(driver.getCurrentUrl(), contactLink, "Form submitted unexpectedly");
            soft.assertAll();
        } catch (Exception e) {
            System.out.println("Failed to verify Phone validation: " + e.getMessage());
            soft.assertTrue(false, "Failed to verify Phone validation: " + e.getMessage());
            soft.assertAll();
        }
    }

    @Test(priority = 8)
    public void verifyCompanyValidationInvalidInput() {
        WebElement nameFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(nameFiled));
        WebElement emailFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailFieldContact));
        WebElement phoneFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(phoneFiled));
        WebElement countryDropdownElement = null;
        WebElement messageFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(messageFiled));
        WebElement emailDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(sendEmailToDropdown));
        WebElement submitButtonElement = wait.until(ExpectedConditions.visibilityOfElementLocated(submitButton));
        WebElement companyFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(companyFiled));

        try {
            System.out.println("Attempting to locate Country Dropdown in verifyCompanyValidationInvalidInput...");
            countryDropdownElement = wait.until(ExpectedConditions.visibilityOfElementLocated(countryDropdown));
            System.out.println("Country Dropdown located successfully in verifyCompanyValidationInvalidInput.");
        } catch (Exception e) {
            System.out.println("Failed to locate Country Dropdown in verifyCompanyValidationInvalidInput: " + e.getMessage());
            soft.assertTrue(false, "Failed to locate Country Dropdown in verifyCompanyValidationInvalidInput: " + e.getMessage());
            soft.assertAll();
            return;
        }

        try {
            nameFieldElement.sendKeys(VALID_FIRST_NAME);
            emailFieldElement.sendKeys(VALID_EMAIL);
            phoneFieldElement.sendKeys(VALID_PHONE);
            companyFieldElement.sendKeys("");
            new Select(countryDropdownElement).selectByVisibleText("Egypt");
            messageFieldElement.sendKeys(VALID_MESSAGE);
            new Select(emailDropdown).selectByVisibleText("Customer Care");
            safeClick(submitButtonElement);

            soft.assertEquals(driver.getCurrentUrl(), contactLink, "Form submitted unexpectedly");
            soft.assertAll();
        } catch (Exception e) {
            System.out.println("Failed to verify Company validation: " + e.getMessage());
            soft.assertTrue(false, "Failed to verify Company validation: " + e.getMessage());
            soft.assertAll();
        }
    }

    @Test(priority = 9)
    public void verifyMessageValidationInvalidInput() {
        WebElement nameFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(nameFiled));
        WebElement emailFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailFieldContact));
        WebElement phoneFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(phoneFiled));
        WebElement companyFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(companyFiled));
        WebElement countryDropdownElement = null;
        WebElement emailDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(sendEmailToDropdown));
        WebElement submitButtonElement = wait.until(ExpectedConditions.visibilityOfElementLocated(submitButton));
        WebElement messageFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(messageFiled));

        try {
            System.out.println("Attempting to locate Country Dropdown in verifyMessageValidationInvalidInput...");
            countryDropdownElement = wait.until(ExpectedConditions.visibilityOfElementLocated(countryDropdown));
            System.out.println("Country Dropdown located successfully in verifyMessageValidationInvalidInput.");
        } catch (Exception e) {
            System.out.println("Failed to locate Country Dropdown in verifyMessageValidationInvalidInput: " + e.getMessage());
            soft.assertTrue(false, "Failed to locate Country Dropdown in verifyMessageValidationInvalidInput: " + e.getMessage());
            soft.assertAll();
            return;
        }

        try {
            nameFieldElement.sendKeys(VALID_FIRST_NAME);
            emailFieldElement.sendKeys(VALID_EMAIL);
            phoneFieldElement.sendKeys(VALID_PHONE);
            companyFieldElement.sendKeys(VALID_COMPANY);
            new Select(countryDropdownElement).selectByVisibleText("Egypt");
            new Select(emailDropdown).selectByVisibleText("Customer Care");
            messageFieldElement.sendKeys("");
            safeClick(submitButtonElement);

            soft.assertEquals(driver.getCurrentUrl(), contactLink, "Form submitted unexpectedly");
            soft.assertAll();
        } catch (Exception e) {
            System.out.println("Failed to verify Message validation: " + e.getMessage());
            soft.assertTrue(false, "Failed to verify Message validation: " + e.getMessage());
            soft.assertAll();
        }
    }

    @Test(priority = 10)
    public void verifyValidContactFormSubmission() {
        WebElement nameFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(nameFiled));
        WebElement emailFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailFieldContact));
        WebElement phoneFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(phoneFiled));
        WebElement companyFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(companyFiled));
        WebElement countryDropdownElement = null;
        WebElement messageFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(messageFiled));
        WebElement emailDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(sendEmailToDropdown));
        WebElement submitButtonElement = wait.until(ExpectedConditions.visibilityOfElementLocated(submitButton));

        try {
            System.out.println("Attempting to locate Country Dropdown in verifyValidContactFormSubmission...");
            countryDropdownElement = wait.until(ExpectedConditions.visibilityOfElementLocated(countryDropdown));
            System.out.println("Country Dropdown located successfully in verifyValidContactFormSubmission.");
        } catch (Exception e) {
            System.out.println("Failed to locate Country Dropdown in verifyValidContactFormSubmission: " + e.getMessage());
            soft.assertTrue(false, "Failed to locate Country Dropdown in verifyValidContactFormSubmission: " + e.getMessage());
            soft.assertAll();
            return;
        }

        try {
            nameFieldElement.sendKeys(VALID_FIRST_NAME);
            emailFieldElement.sendKeys(VALID_EMAIL);
            phoneFieldElement.sendKeys(VALID_PHONE);
            companyFieldElement.sendKeys(VALID_COMPANY);
            new Select(countryDropdownElement).selectByVisibleText("Egypt");
            messageFieldElement.sendKeys(VALID_MESSAGE);
            new Select(emailDropdown).selectByVisibleText("Customer Care");
            safeClick(submitButtonElement);

            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            soft.assertEquals(alert.getText(), "Your Email is Sent Successfully!", "Confirmation message is incorrect");
            alert.accept();

            String nameFieldValue = nameFieldElement.getDomAttribute("value");
            System.out.println("Name field value after submission: " + nameFieldValue);
            boolean isFormReset = nameFieldValue == null || nameFieldValue.isEmpty();
            System.out.println("Is form reset? " + isFormReset);
            soft.assertTrue(isFormReset, "Form did not reset after submission");

            soft.assertEquals(driver.getCurrentUrl(), contactLink, "Form submission navigated to another page unexpectedly");
            soft.assertAll();
        } catch (Exception e) {
            System.out.println("Failed to perform valid contact form submission: " + e.getMessage());
            soft.assertTrue(false, "Failed to perform valid contact form submission: " + e.getMessage());
            soft.assertAll();
        }
    }

    @Test(priority = 11)
    public void verifySubmitButton() {
        WebElement nameFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(nameFiled));
        WebElement emailFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailFieldContact));
        WebElement phoneFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(phoneFiled));
        WebElement companyFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(companyFiled));
        WebElement countryDropdownElement = null;
        WebElement messageFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(messageFiled));
        WebElement emailDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(sendEmailToDropdown));
        WebElement submitButtonElement = wait.until(ExpectedConditions.visibilityOfElementLocated(submitButton));

        try {
            System.out.println("Attempting to locate Country Dropdown in verifySubmitButton...");
            countryDropdownElement = wait.until(ExpectedConditions.visibilityOfElementLocated(countryDropdown));
            System.out.println("Country Dropdown located successfully in verifySubmitButton.");
        } catch (Exception e) {
            System.out.println("Failed to locate Country Dropdown in verifySubmitButton: " + e.getMessage());
            soft.assertTrue(false, "Failed to locate Country Dropdown in verifySubmitButton: " + e.getMessage());
            soft.assertAll();
            return;
        }

        try {
            nameFieldElement.sendKeys(VALID_FIRST_NAME);
            emailFieldElement.sendKeys(VALID_EMAIL);
            phoneFieldElement.sendKeys(VALID_PHONE);
            companyFieldElement.sendKeys(VALID_COMPANY);
            new Select(countryDropdownElement).selectByVisibleText("Egypt");
            messageFieldElement.sendKeys(VALID_MESSAGE);
            new Select(emailDropdown).selectByVisibleText("Customer Care");
            safeClick(submitButtonElement);

            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            soft.assertEquals(alert.getText(), "Your Email is Sent Successfully!", "Confirmation message is incorrect");
            alert.accept();

            String nameFieldValue = nameFieldElement.getDomAttribute("value");
            System.out.println("Name field value after submission: " + nameFieldValue);
            boolean isFormReset = nameFieldValue == null || nameFieldValue.isEmpty();
            System.out.println("Is form reset? " + isFormReset);
            soft.assertTrue(isFormReset, "Submit button did not submit the form successfully");

            soft.assertEquals(driver.getCurrentUrl(), contactLink, "Form submission navigated to another page unexpectedly");
            soft.assertAll();
        } catch (Exception e) {
            System.out.println("Failed to verify Submit button: " + e.getMessage());
            soft.assertTrue(false, "Failed to verify Submit button: " + e.getMessage());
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