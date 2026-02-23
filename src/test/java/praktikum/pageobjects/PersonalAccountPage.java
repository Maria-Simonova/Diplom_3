package praktikum.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import io.qameta.allure.Step;

public class PersonalAccountPage {
    private WebDriver driver;

    @FindBy(xpath = PersonalAccountPageLocators.LOGOUT_BUTTON)
    private WebElement logoutButton;

    @FindBy(xpath = PersonalAccountPageLocators.CONSTRUCTOR_BUTTON)
    private WebElement constructorButton;

    public PersonalAccountPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @Step("Выход из аккаунта")
    public void clickLogoutButton() {
        logoutButton.click();
    }

    @Step("Переход в конструктор")
    public void clickConstructorButton() {
        constructorButton.click();
    }
}