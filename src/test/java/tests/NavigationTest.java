package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;
import utils.DriverFactory;

import java.time.Duration;
import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Epic("Навигация")
@Feature("Переходы между разделами")
public class NavigationTest {

    private WebDriver driver;
    private FluentWait<WebDriver> fluentWait;

    // ✅ ИСПОЛЬЗУЙТЕ РАБОЧИЙ URL!
    private static final String BASE_URL = "https://stellarburgers.education-services.ru/";

    @BeforeEach
    void setUp() {
        driver = DriverFactory.getDriver("chrome");
        driver.get(BASE_URL); // без пробелов!

        fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(20))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(org.openqa.selenium.NoSuchElementException.class)
                .ignoring(org.openqa.selenium.StaleElementReferenceException.class);
    }

    @Test
    @DisplayName("Открытие формы входа и возврат в конструктор")
    @Story("Пользователь открывает ЛК (модалку), затем возвращается в конструктор")
    public void shouldOpenProfileFormAndReturnToConstructor() {
        // 1. Открыть модальное окно "Войти в аккаунт"
        fluentWait.until((Function<WebDriver, Boolean>) d -> {
            d.findElement(By.xpath("//button[text()='Войти в аккаунт']")).click();
            return true;
        });

        // 2. Убедиться, что поля формы видны
        fluentWait.until((Function<WebDriver, Boolean>) d ->
                d.findElements(By.xpath("//label[text()='Email']/following-sibling::input")).size() > 0
        );

        // 3. Перейти в конструктор через кнопку "Конструктор"
        fluentWait.until((Function<WebDriver, Boolean>) d -> {
            d.findElement(By.xpath("//p[text()='Конструктор']")).click();
            return true;
        });

        // 4. Проверить, что мы на главной
        assertEquals(BASE_URL, driver.getCurrentUrl());
    }

    @Test
    @DisplayName("Открытие формы входа и возврат через логотип")
    @Story("Пользователь открывает ЛК (модалку), затем возвращается в конструктор через логотип")
    public void shouldOpenProfileFormAndReturnViaLogo() {
        // 1. Открыть модальное окно
        fluentWait.until((Function<WebDriver, Boolean>) d -> {
            d.findElement(By.xpath("//button[text()='Войти в аккаунт']")).click();
            return true;
        });

        // 2. Убедиться, что форма открыта
        fluentWait.until((Function<WebDriver, Boolean>) d ->
                d.findElements(By.xpath("//button[text()='Войти']")).size() > 0
        );

        // 3. Клик по логотипу
        fluentWait.until((Function<WebDriver, Boolean>) d -> {
            d.findElement(By.cssSelector("div.AppHeader_header__logo__2D0X2 a")).click();
            return true;
        });

        // 4. Проверить возврат на главную
        assertEquals(BASE_URL, driver.getCurrentUrl());
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}