package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;
import utils.DriverFactory;

import java.time.Duration;
import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Регистрация")
@Feature("Создание нового пользователя")
public class RegistrationTest {

    private WebDriver driver;
    private FluentWait<WebDriver> fluentWait;

    private static final String BASE_URL = "https://stellarburgers.education-services.ru/";

    @BeforeEach
    void setUp() {
        driver = DriverFactory.getDriver("chrome");
        driver.get(BASE_URL);

        fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(20))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(org.openqa.selenium.NoSuchElementException.class)
                .ignoring(org.openqa.selenium.StaleElementReferenceException.class);
    }

    @Test
    @DisplayName("Успешная регистрация и автоматический вход")
    @Story("Пользователь регистрируется и сразу входит в систему")
    public void shouldRegisterAndLoginSuccessfully() {
        // 1. Открыть модальное окно входа
        fluentWait.until((Function<WebDriver, Boolean>) d -> {
            d.findElement(By.xpath("//button[text()='Войти в аккаунт']")).click();
            return true;
        });

        // 2. Переключиться на регистрацию
        fluentWait.until((Function<WebDriver, Boolean>) d -> {
            d.findElement(By.xpath("//a[text()='Зарегистрироваться']")).click();
            return true;
        });

        // 3. Убедиться, что форма регистрации открыта (появились поля)
        fluentWait.until((Function<WebDriver, Boolean>) d ->
                d.findElements(By.xpath("//label[text()='Имя']/following-sibling::input")).size() > 0
        );

        // 4. Генерируем данные
        String email = "user_" + System.currentTimeMillis() + "@test.com";
        String name = "Test User";
        String password = "Password123";

        // 5. Заполняем форму регистрации (через label → input)
        fluentWait.until((Function<WebDriver, Boolean>) d -> {
            d.findElement(By.xpath("//label[text()='Имя']/following-sibling::input")).sendKeys(name);
            return true;
        });
        fluentWait.until((Function<WebDriver, Boolean>) d -> {
            d.findElement(By.xpath("//label[text()='Email']/following-sibling::input")).sendKeys(email);
            return true;
        });
        fluentWait.until((Function<WebDriver, Boolean>) d -> {
            d.findElement(By.xpath("//label[text()='Пароль']/following-sibling::input")).sendKeys(password);
            return true;
        });
        // 6. Нажимаем "Зарегистрироваться"
        fluentWait.until((Function<WebDriver, Boolean>) d -> {
            d.findElement(By.xpath("//button[text()='Зарегистрироваться']")).click();
            return true;
        });

        // 7. Ждём появления формы входа (после регистрации нас перебрасывает на /login)
        fluentWait.until((Function<WebDriver, Boolean>) d ->
                d.getCurrentUrl().contains("/login")
        );
        fluentWait.until((Function<WebDriver, Boolean>) d ->
                d.findElements(By.xpath("//label[text()='Email']/following-sibling::input")).size() > 0
        );

        // 8. Вводим те же данные для входа
        fluentWait.until((Function<WebDriver, Boolean>) d -> {
            d.findElement(By.xpath("//label[text()='Email']/following-sibling::input")).sendKeys(email);
            return true;
        });
        fluentWait.until((Function<WebDriver, Boolean>) d -> {
            d.findElement(By.xpath("//label[text()='Пароль']/following-sibling::input")).sendKeys(password);
            return true;
        });

        // 9. Нажимаем "Войти"
        fluentWait.until((Function<WebDriver, Boolean>) d -> {
            d.findElement(By.xpath("//button[text()='Войти']")).click();
            return true;
        });

        // 12. Проверяем активность вкладки "Булки" на главной
        Boolean isBunsActive = fluentWait.until((Function<WebDriver, Boolean>) d -> {
            String tabClass = d.findElement(
                    By.xpath("//span[text()='Булки']/ancestor::div[contains(@class, 'tab_tab_')]")
            ).getAttribute("class");
            return tabClass != null && tabClass.contains("tab_tab_type_current");
        });

        assertTrue(isBunsActive, "После входа должна быть активна вкладка 'Булки'");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}