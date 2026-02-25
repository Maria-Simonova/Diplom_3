package praktikum.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import praktikum.pageobjects.*;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.assertTrue;
import io.qameta.allure.junit4.DisplayName;

@RunWith(Parameterized.class)
@DisplayName("Тесты личного кабинета")
public class PersonalAccountPageTest {
    private WebDriver driver;
    private String browserName;
    private String email = "frodo.baggins@shire.com";
    private String password = "MyPrecious1";
    private String firstName = "Frodo Baggins";
    private String userId;
    private String accessToken;
    private UserApi userApi = new UserApi();

    public PersonalAccountPageTest(String browserName) {
        this.browserName = browserName;
    }

    @Parameterized.Parameters(name = "Браузер: {0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"yandex"}
        });
    }

    @Before
    public void setup() {
        driver = BrowserDriverFactory.getDriver(browserName);

        User userToCreate = new User(email, password, firstName);
        Response registerResponse = userApi.createUser(userToCreate);
        userId = registerResponse.jsonPath().getString("user.id");

        User loginUser = new User(email, password, firstName);
        Response loginResponse = userApi.loginUser(loginUser);
        accessToken = userApi.extractAndFormatToken(loginResponse);

        driver.get("https://stellarburgers.education-services.ru/");
    }

    @Test
    public void testLogout() {
        if (!driver.getCurrentUrl().contains("/account")) {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.enterEmail(email);
            loginPage.enterPassword(password);
            loginPage.clickLoginButton();
        }

        assertTrue(driver.getCurrentUrl().contains("/account"));

        PersonalAccountPage personalAccountPage = new PersonalAccountPage(driver);
        personalAccountPage.clickLogoutButton();

        assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Test
    public void testConstructorButton() {
        if (!driver.getCurrentUrl().contains("/account")) {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.enterEmail(email);
            loginPage.enterPassword(password);
            loginPage.clickLoginButton();
        }

        assertTrue(driver.getCurrentUrl().contains("/account"));

        PersonalAccountPage personalAccountPage = new PersonalAccountPage(driver);
        personalAccountPage.clickConstructorButton();

        assertTrue(driver.getCurrentUrl().contains("/constructor"));
    }

    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
        if (userId != null && !userId.isEmpty()) {
            userApi.deleteUser(userId);
        }
    }
}