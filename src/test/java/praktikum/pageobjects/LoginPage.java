package praktikum.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import io.qameta.allure.Step;

public class LoginPage {
    private WebDriver driver;

    @FindBy(css = LoginPageLocators.EMAIL_INPUT)
    private WebElement emailInput;

    @FindBy(css = LoginPageLocators.PASSWORD_INPUT)
    private WebElement passwordInput;

    @FindBy(css = LoginPageLocators.LOGIN_BUTTON)
    private WebElement loginButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @Step("Ввод email: {email}")
    public void enterEmail(String email) {
        emailInput.clear();
        emailInput.sendKeys(email);
    }

    @Step("Ввод пароля")
    public void enterPassword(String password) {
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    @Step("Нажатие на кнопку 'Войти'")
    public void clickLoginButton() {
        loginButton.click();
    }
}
