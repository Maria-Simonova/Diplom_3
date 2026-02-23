package praktikum.pageobjects;

public class LoginPageLocators {
    public static final String EMAIL_INPUT = ".input__textfield[type='text']";
    public static final String PASSWORD_INPUT = "input[type='password']";
    public static final String LOGIN_BUTTON = ".button_button_type_primary__1O7Bx";
    public static final String SUCCESS_MESSAGE = "//p[contains(text(), 'Вы успешно вошли')]";
    public static final String ERROR_MESSAGE = "//p[contains(text(), 'Неверный логин или пароль')]";
}