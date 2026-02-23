package praktikum.pageobjects;

import org.openqa.selenium.By;

public class RegistrationPageLocators {
    public static final By NAME_INPUT_CLICK = By.cssSelector(".input__textfield");
    public static final By NAME_INPUT = By.cssSelector(".input__input.text_type_main-default[name='name']");
    public static final By EMAIL_INPUT = By.xpath("(//input[@name='name'])[2]");
    public static final By PASSWORD_INPUT = By.cssSelector("input[type='password']");
    public static final By REGISTER_BUTTON = By.cssSelector("//button[.='Зарегистрироваться']");
    public static final By ERROR_MESSAGE = By.xpath("//p[contains(text(), 'Пароль должен быть не менее 6 символов')]");
    public static final By LOGIN_LINK = By.cssSelector("a[href='/login']");
}