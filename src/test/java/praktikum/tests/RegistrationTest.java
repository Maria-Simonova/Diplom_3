package praktikum.tests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import praktikum.pageobjects.BrowserDriverFactory;
import praktikum.pageobjects.RegistrationPage;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.assertTrue;
import io.qameta.allure.junit4.DisplayName;

@RunWith(Parameterized.class)
@DisplayName("Тесты регистрации")
public class RegistrationTest {
    private WebDriver driver;
    private String browserName;

    public RegistrationTest(String browserName) {
        this.browserName = browserName;
    }

    @Parameterized.Parameters(name = "Браузер: {0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"yandex"}
        });
    }

    @Before
    public void setUp() {
        driver = BrowserDriverFactory.getDriver(browserName);
    }

    @Test
    public void testSuccessfulRegistration() {
        driver.get("https://stellarburgers.education-services.ru/register");
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.enterName("Frodo Baggins");
        registrationPage.enterEmail("frodo.baggins@shire.com");
        registrationPage.enterPassword("MyPrecious1");
        registrationPage.clickRegisterButton();
        assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Test
    public void testRegistrationWithInvalidPassword() {
        driver.get("https://stellarburgers.education-services.ru/register");
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.enterName("Frodo Baggins");
        registrationPage.enterEmail("frodo.baggins@shire.com");
        registrationPage.enterPassword("123");
        registrationPage.clickRegisterButton();
        assertTrue(driver.getPageSource().contains("Пароль должен быть не менее 6 символов"));
    }

    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}