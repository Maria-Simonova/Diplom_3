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
import io.qameta.allure.junit4.DisplayName;

@RunWith(Parameterized.class)
@DisplayName("Тесты переключения по вкладкам конструктора")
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
    public void testNavigateToBuns() {
        mainPage.navigateToSection("Соусы");
        assertTrue("Вкладка 'Соусы' не стала активной", mainPage.isSectionActive("Соусы"));

        mainPage.navigateToSection("Булки");
        assertTrue("Вкладка 'Булки' не стала активной после переключения", mainPage.isSectionActive("Булки"));
    }

    @Test
    public void testNavigateToSauces() {
        mainPage.navigateToSection("Соусы");
        assertTrue("Вкладка 'Соусы' не стала активной", mainPage.isSectionActive("Соусы"));
    }

    @Test
    public void testNavigateToFillings() {
        mainPage.navigateToSection("Начинки");
        assertTrue("Вкладка 'Начинки' не стала активной", mainPage.isSectionActive("Начинки"));
    }

    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}