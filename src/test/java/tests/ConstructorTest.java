package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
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

    @ParameterizedTest
    @ValueSource(strings = {"chrome"})
    @DisplayName("Переход к разделу 'Булки'")
    @Story("Активируется вкладка 'Булки'")
    public void shouldSwitchToBunsTab(String browser) {
        setup(browser);
        mainPage.clickBunsTab();
        assertTrue(mainPage.isBunsTabActive());
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome"})
    @DisplayName("Переход к разделу 'Соусы'")
    @Story("Активируется вкладка 'Соусы'")
    public void shouldSwitchToSaucesTab(String browser) {
        setup(browser);
        mainPage.clickSaucesTab();
        assertTrue(mainPage.isSaucesTabActive());
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome"})
    @DisplayName("Переход к разделу 'Начинки'")
    @Story("Активируется вкладка 'Начинки'")
    public void shouldSwitchToFillingsTab(String browser) {
        setup(browser);
        mainPage.clickFillingsTab();
        assertTrue(mainPage.isFillingsTabActive());
    }

    private void setup(String browser) {
        driver = DriverFactory.getDriver(browser);

        driver.get("https://stellarburgers.education-services.ru/");
        mainPage = new MainPage(driver);
        mainPage.waitForMainPage();
    }

    @AfterEach
    void tearDown(TestInfo testInfo) {
        if (driver != null) {
            String displayName = testInfo.getDisplayName()
                    .replaceAll("[^a-zA-Z0-9_\\-\\s]", "_")
                    .replace(" ", "_");
            String screenshotPath = "target/screenshots/" + displayName + ".png";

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