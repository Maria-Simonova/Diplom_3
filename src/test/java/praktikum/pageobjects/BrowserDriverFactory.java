package praktikum.pageobjects;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserDriverFactory {

    @Step("Запуск браузера: {browserName}")
    public static WebDriver getDriver(String browserName) {
        WebDriver driver = null;
        switch (browserName.toLowerCase()) {
            case "yandex":
                // Принудительно указываем версию ChromeDriver, совместимую с Яндекс.Браузером 106 (основан на Chrome 106)
                WebDriverManager.chromedriver().driverVersion("106.0.5249.61").setup();
                ChromeOptions yandexOptions = new ChromeOptions();
                yandexOptions.addArguments("--no-sandbox", "--disable-dev-shm-usage");
                yandexOptions.setBinary("/Applications/Yandex.app/Contents/MacOS/Yandex");
                driver = new ChromeDriver(yandexOptions);
                break;
            default:
                throw new IllegalArgumentException("Браузер не поддерживается: " + browserName);
        }
        return driver;
    }
}