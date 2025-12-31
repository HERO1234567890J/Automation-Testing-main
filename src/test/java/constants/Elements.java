package constants;

import org.openqa.selenium.By;

public class Elements {

    // 1. Home - Nav Bar
    public static By homeButton = By.className("home-navlink");
    public static By contactButton = By.className("home-navlink2");
    public static By registerButton = By.className("home-navlink1");
    public static By exploreProductsButton = By.cssSelector(".home-right-side .solid-button-container .solid-button-button");

    // 1. Home - Other Elements
    public static By exploreButton = By.cssSelector(".solid-button-container .solid-button-button");
    public static By turkishButton = By.cssSelector(".home-container03 .outline-button-container .outline-button-button");
    public static By frenchButton = By.cssSelector(".home-container05 .outline-button-container .outline-button-button");
    public static By espressoButton = By.cssSelector(".home-container07 .outline-button-container .outline-button-button");
    public static By arabicButton = By.cssSelector(".home-container08 .outline-button-container .outline-button-button");
    public static By productsSection = By.className("home-cards-container");

    // 2. Contact - Nav Bar
    public static By homeButtonContact = By.id("home-link");
    public static By contactButtonContact = By.id("contact-link");
    public static By registerButtonContact = By.id("register-link");

    // 2. Contact - Other Elements
    public static By sendEmailToDropdown = By.id("select");
    public static By countryDropdown = By.id("selectCountry");
    public static By nameFiled = By.id("name");
    public static By emailFieldContact = By.id("email");
    public static By phoneFiled = By.id("phone");
    public static By companyFiled = By.id("company");
    public static By messageFiled = By.id("message");
    public static By submitButton = By.id("submit-button");

    // 3. Login - Nav Bar
    public static By homeButtonLogin = By.xpath("//a[@href='index.html' and @class='login-navlink' and text()='Home']");
    public static By contactButtonLogin = By.xpath("//a[@href='contact.html' and @class='login-navlink' and text()='Contact']");
    public static By registerButtonLogin = By.xpath("//a[@href='register.html' and @class='login-navlink' and contains(text(), 'Register')]");

    // 3. Login - Other Elements
    public static By emailFiledLogin = By.id("loginEmail");
    public static By passwordFiledLogin = By.id("loginPassword");
    public static By loginButton = By.id("log");
    public static final By dontHaveAccountLink = By.id("register-link");

    // 4. Register - Nav Bar
    public static By homeButtonRegister = By.xpath("//a[@class='register-navlink' and text()='Home']");
    public static By contactButtonRegister = By.xpath("//a[@class='register-navlink' and text()='Contact']");
    public static By registerButtonRegister = By.xpath("//a[@class='register-navlink' and text()='Register']");

    // 4. Register - Other Elements
    public static By alreadyRegistered = By.id("login-link");
    public static By firstNameFiled = By.id("fname");
    public static By lastNameFiled = By.id("lname");
    public static By emailFiledRegister = By.id("email");
    public static By passwordFiledRegister = By.id("password");
    public static By confirmPasswordFiled = By.id("cpassword");
    public static By registerSubmitButton = By.id("reg");
    public static By firstNameError = By.id("l1");
    public static By lastNameError = By.id("l2");
    public static By emailErrorRegister = By.id("l3");
    public static By passwordErrorRegister = By.id("l4");
    public static By confirmPasswordError = By.id("l5");

    // 5. Turkish - Nav Bar
    public static By homeButtonTurkish = By.id("home-link");
    public static By contactButtonTurkish = By.id("contact-link");
    public static By registerButtonTurkish = By.id("register-link");

    // 5. Turkish - Other Elements
    public static By contactUsButtonTurkish = By.id("contact-button");

    // 6. French - Nav Bar
    public static By homeButtonFrench = By.id("home-link");
    public static By contactButtonFrench = By.id("contact-link");
    public static By registerButtonFrench = By.id("register-link");

    // 6. French - Other Elements
    public static By contactUsButtonFrench = By.id("contact-button");

    // 7. Espresso - Nav Bar
    public static By homeButtonEspresso = By.id("home-link");
    public static By contactButtonEspresso = By.id("contact-link");
    public static By registerButtonEspresso = By.id("register-link");

    // 7. Espresso - Other Elements
    public static By contactUsButtonEspresso = By.id("contact-button");

    // 8. Arabic - Nav Bar
    public static By homeButtonArabic = By.id("home-link");
    public static By contactButtonArabic = By.id("contact-link");
    public static By registerButtonArabic = By.id("register-link");

    // 8. Arabic - Other Elements
    public static By contactUsButtonArabic = By.id("contact-button");

    // General Elements (used across pages)
    public static By anyErrorMessage = By.cssSelector(".error-message");
}