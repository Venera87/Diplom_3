package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;
import pages.MainPage;
import utils.DriverFactory;

import java.time.Duration;
import java.util.Objects;
import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Авторизация")
@Feature("Вход в систему")
public class LoginTest {

    private WebDriver driver;
    private FluentWait<WebDriver> fluentWait;

    @BeforeEach
    void setUp() {
        driver = DriverFactory.getDriver("chrome");

        driver.get("https://stellarburgers.education-services.ru/");

        // Настройка FluentWait: 20 секунд, опрос каждые 500 мс, игнорируем TimeoutException при необходимости
        fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(20))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(org.openqa.selenium.TimeoutException.class);
    }

    @Test
    @DisplayName("Успешный вход с главной страницы")
    @Story("Пользователь может войти в аккаунт")
    public void shouldLoginFromMainPage() {
        // Открыть модальное окно входа
        fluentWait.until((Function<WebDriver, Boolean>) d -> {
            d.findElement(By.xpath("//button[text()='Войти в аккаунт']")).click();
            return true;
        });

        // Ввести email
        fluentWait.until((Function<WebDriver, Boolean>) d -> {
            d.findElement(By.xpath("//label[text()='Email']/following-sibling::input")).sendKeys("Zakharova_50@gmail.com");
            return true;
        });

        // Ввести пароль
        fluentWait.until((Function<WebDriver, Boolean>) d -> {
            d.findElement(By.xpath("//label[text()='Пароль']/following-sibling::input")).sendKeys("Zakharova_50@gmail.com");
            return true;
        });

        // Нажать "Войти"
        fluentWait.until((Function<WebDriver, Boolean>) d -> {
            d.findElement(By.xpath("//button[text()='Войти']")).click();
            return true;
        });


        // Вернуться в конструктор
        fluentWait.until((Function<WebDriver, Boolean>) d -> {
            d.findElement(By.xpath("//p[text()='Конструктор']")).click();
            return true;
        });

        // Проверить активность вкладки "Булки"
        Boolean isBunsActive = fluentWait.until((Function<WebDriver, Boolean>) d -> {
            String tabClass = d.findElement(
                    By.xpath("//span[text()='Булки']/ancestor::div[contains(@class, 'tab_tab_')]")
            ).getAttribute("class");
            return tabClass != null && tabClass.contains("tab_tab_type_current");
        });

        assertTrue(isBunsActive, "Вкладка 'Булки' должна быть активна после возврата в конструктор");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}


