package praktikum.tests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import praktikum.pageobjects.BrowserDriverFactory;
import praktikum.pageobjects.MainPage;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class ConstructorPageTest {
    private WebDriver driver;
    private MainPage mainPage;
    private String browserName;

    public ConstructorPageTest(String browserName) {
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
        driver.get("https://stellarburgers.education-services.ru/");
        mainPage = new MainPage(driver);
    }

    @Test
    public void testBunsButtonIsClickable() {
        assertTrue(mainPage.getBunsButton().isDisplayed());
        assertTrue(mainPage.getBunsButton().isEnabled());
    }

    @Test
    public void testSauceButtonIsClickable() {
        assertTrue(mainPage.getSauceButton().isDisplayed());
        assertTrue(mainPage.getSauceButton().isEnabled());
    }

    @Test
    public void testFillingsButtonIsClickable() {
        assertTrue(mainPage.getFillingsButton().isDisplayed());
        assertTrue(mainPage.getFillingsButton().isEnabled());
    }

    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}