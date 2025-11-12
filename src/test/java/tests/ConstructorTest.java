package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import pages.MainPage;
import utils.DriverFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Конструктор")
@Feature("Работа с ингредиентами")
public class ConstructorTest {

    private WebDriver driver;
    private MainPage mainPage;

    @BeforeEach
    void setUp() {
        String browser = System.getProperty("browser", "chrome");
        driver = DriverFactory.getDriver(browser);
        driver.get("https://stellarburgers.education-services.ru/");
        mainPage = new MainPage(driver);
        mainPage.waitForMainPage();
    }

    @Test
    @DisplayName("Переход к разделу 'Булки'")
    @Story("Активируется вкладка 'Булки'")
    public void shouldSwitchToBunsTab() {
        mainPage.clickBunsTab();
        assertTrue(mainPage.isBunsTabActive());
    }

    @Test
    @DisplayName("Переход к разделу 'Соусы'")
    @Story("Активируется вкладка 'Соусы'")
    public void shouldSwitchToSaucesTab() {
        mainPage.clickSaucesTab();
        assertTrue(mainPage.isSaucesTabActive());
    }

    @Test
    @DisplayName("Переход к разделу 'Начинки'")
    @Story("Активируется вкладка 'Начинки'")
    public void shouldSwitchToFillingsTab() {
        mainPage.clickFillingsTab();
        assertTrue(mainPage.isFillingsTabActive());
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            String testName = Thread.currentThread().getStackTrace()[2].getMethodName();
            String screenshotPath = "target/screenshots/" + testName + ".png";

            try {
                Files.createDirectories(Paths.get("target/screenshots"));
                Files.copy(
                        ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath(),
                        Paths.get(screenshotPath)
                );
            } catch (IOException e) {
                System.err.println("Ошибка сохранения скриншота: " + e.getMessage());
            }
            driver.quit();
        }
    }
}