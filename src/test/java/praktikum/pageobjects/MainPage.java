package praktikum.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.qameta.allure.Step;
import java.time.Duration;

public class MainPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//div[./span[text()='Булки']]")
    private WebElement bunsTab;

    @FindBy(xpath = "//div[./span[text()='Соусы']]")
    private WebElement sauceTab;

    @FindBy(xpath = "//div[./span[text()='Начинки']]")
    private WebElement fillingsTab;

    @FindBy(xpath = MainPageLocators.PERSONAL_ACCOUNT_BUTTON)
    private WebElement personalAccountButton;

    @FindBy(xpath = MainPageLocators.LOGIN_BUTTON)
    private WebElement loginButton;

    @FindBy(xpath = MainPageLocators.CONSTRUCTOR_BUTTON)
    private WebElement constructorButton;

    @FindBy(xpath = "//h2[text()='Булки']")
    private WebElement bunsSectionTitle;

    @FindBy(xpath = "//h2[text()='Соусы']")
    private WebElement saucesSectionTitle;

    @FindBy(xpath = "//h2[text()='Начинки']")
    private WebElement fillingsSectionTitle;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @Step("Клик по кнопке 'Личный кабинет'")
    public void clickPersonalAccountButton() {
        personalAccountButton.click();
    }

    @Step("Клик по кнопке 'Войти в аккаунт'")
    public void clickLoginButton() {
        loginButton.click();
    }

    @Step("Клик по кнопке 'Конструктор'")
    public void clickConstructorButton() {
        constructorButton.click();
    }

    @Step("Переход к разделу: {sectionName}")
    public void navigateToSection(String sectionName) {
        WebElement tab = getTabElement(sectionName);

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", tab);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", tab);

        wait.until(ExpectedConditions.attributeContains(
                getTabLocator(sectionName),
                "class",
                "tab_tab_type_current__"
        ));
    }

    @Step("Проверка активности секции: {sectionName}")
    public boolean isSectionActive(String sectionName) {
        WebElement tab = getTabElement(sectionName);
        String classAttribute = tab.getAttribute("class");
        return classAttribute != null && classAttribute.contains("tab_tab_type_current__");
    }

    @Step("Проверка видимости контента секции: {sectionName}")
    public boolean isSectionContentVisible(String sectionName) {
        WebElement sectionTitle = getSectionTitleElement(sectionName);
        return sectionTitle.isDisplayed();
    }

    private WebElement getTabElement(String sectionName) {
        switch (sectionName) {
            case "Булки":
                return bunsTab;
            case "Соусы":
                return sauceTab;
            case "Начинки":
                return fillingsTab;
            default:
                throw new IllegalArgumentException("Неизвестная секция: " + sectionName);
        }
    }

    private By getTabLocator(String sectionName) {
        switch (sectionName) {
            case "Булки":
                return By.xpath("//div[./span[text()='Булки']]");
            case "Соусы":
                return By.xpath("//div[./span[text()='Соусы']]");
            case "Начинки":
                return By.xpath("//div[./span[text()='Начинки']]");
            default:
                throw new IllegalArgumentException("Неизвестная секция: " + sectionName);
        }
    }

    private WebElement getSectionTitleElement(String sectionName) {
        switch (sectionName) {
            case "Булки":
                return bunsSectionTitle;
            case "Соусы":
                return saucesSectionTitle;
            case "Начинки":
                return fillingsSectionTitle;
            default:
                throw new IllegalArgumentException("Неизвестная секция: " + sectionName);
        }
    }

}