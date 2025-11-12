package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProfilePage {
    private WebDriver driver;
    private WebDriverWait wait;

    private final By logoutButton = By.xpath("//button[text()='Выход']");
    private final By profileHeader = By.xpath("//p[text()='В этом разделе вы можете изменить свои персональные данные']");
    private final By constructorLink = By.xpath("//a[@href='/']");
    private final By logo = By.cssSelector("div.AppHeader_header__logo__2D0X2 a");

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Step("Ожидание загрузки личного кабинета")
    public void waitForProfilePage() {
        // Сначала ждём URL
        wait.until(ExpectedConditions.urlContains("/account"));
        // Потом — визуальный элемент
        wait.until(ExpectedConditions.visibilityOfElementLocated(profileHeader));
    }

    @Step("Нажать 'Выход'")
    public void clickLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
        // После выхода — редирект на главную
        wait.until(ExpectedConditions.urlToBe("https://stellarburgers.education-services.ru/"));
    }

    @Step("Нажать 'Конструктор'")
    public void clickConstructor() {
        wait.until(ExpectedConditions.elementToBeClickable(constructorLink)).click();
        wait.until(ExpectedConditions.urlToBe("https://stellarburgers.education-services.ru/"));
    }

    @Step("Нажать логотип")
    public void clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(logo)).click();
        wait.until(ExpectedConditions.urlToBe("https://stellarburgers.education-services.ru/"));
    }
}