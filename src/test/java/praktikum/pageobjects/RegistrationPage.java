package praktikum.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import io.qameta.allure.Step;

public class RegistrationPage {
    private WebDriver driver;

    @FindBy(css = ".input__textfield")
    private WebElement nameInputClick;

    @FindBy(css = ".input__textfield")
    private WebElement nameInput;

    @FindBy(xpath = "(//input[@name='name'])[2]")
    private WebElement emailInput;

    @FindBy(css = "input[type='password']")
    private WebElement passwordInput;

    @FindBy(xpath = "//button[.='Зарегистрироваться']")
    private WebElement registerButton;

    @FindBy(css = "a[href='/login']")
    private WebElement loginLink;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @Step("Переход на страницу входа")
    public void clickLoginLink() {
        loginLink.click();
    }

    @Step("Ввод имени: {name}")
    public void enterName(String name) {
        nameInputClick.click();
        nameInput.sendKeys(name);
    }

    @Step("Ввод email: {email}")
    public void enterEmail(String email) {
        emailInput.click();
        emailInput.sendKeys(email);
    }

    @Step("Ввод пароля")
    public void enterPassword(String password) {
        passwordInput.click();
        passwordInput.sendKeys(password);
    }

    @Step("Нажатие на кнопку регистрации")
    public void clickRegisterButton() {
        registerButton.click();
    }
}