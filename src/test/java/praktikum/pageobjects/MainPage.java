package praktikum.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import io.qameta.allure.Step;

public class MainPage {
    private WebDriver driver;

    @FindBy(xpath = MainPageLocators.PERSONAL_ACCOUNT_BUTTON)
    private WebElement personalAccountButton;

    @FindBy(xpath = MainPageLocators.LOGIN_BUTTON)
    private WebElement loginButton;

    @FindBy(xpath = MainPageLocators.CONSTRUCTOR_BUTTON)
    private WebElement constructorButton;

    @FindBy(xpath = MainPageLocators.BUNS_BUTTON)
    private WebElement bunsButton;

    @FindBy(xpath = MainPageLocators.SAUCE_BUTTON)
    private WebElement sauceButton;

    @FindBy(xpath = MainPageLocators.FILLINGS_BUTTON)
    private WebElement fillingsButton;

    public MainPage(WebDriver driver) {
        this.driver = driver;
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

    @Step("Клик по разделу 'Булки'")
    public void clickBunsButton() {
        bunsButton.click();
    }

    @Step("Клик по разделу 'Соусы'")
    public void clickSauceButton() {
        sauceButton.click();
    }

    @Step("Клик по разделу 'Начинки'")
    public void clickFillingsButton() {
        fillingsButton.click();
    }

    public WebElement getBunsButton() {
        return bunsButton;
    }

    public WebElement getSauceButton() {
        return sauceButton;
    }

    public WebElement getFillingsButton() {
        return fillingsButton;
    }
}