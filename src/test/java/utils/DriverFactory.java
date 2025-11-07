package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public class DriverFactory {

    public static WebDriver getDriver(String browser) {
        if ("chrome".equalsIgnoreCase(browser)) {
            ChromeOptions options = new ChromeOptions();
            configureCommonOptions(options);

            WebDriver driver = new ChromeDriver(options);
            setUpDriverTimeoutsAndWindow(driver);

            // Скрываем признаки автоматизации через CDP
            ((ChromeDriver) driver).executeCdpCommand("Page.addScriptToEvaluateOnNewDocument", Map.of(
                    "source", "Object.defineProperty(navigator, 'webdriver', {get: () => undefined})"
            ));

            return driver;

        } else if ("yandex".equalsIgnoreCase(browser)) {
            ChromeOptions options = new ChromeOptions();
            configureCommonOptions(options);

            // Укажите путь к исполняемому файлу Яндекс.Браузера на вашей системе
            // Для Windows путь обычно выглядит так:
            // options.setBinary("C:\\Users\\ВашеИмя\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe");
            // options.setBinary("C:\\Program Files\\Yandex\\YandexBrowser\\Application\\browser.exe");

            // Пример (раскомментируйте и укажите актуальный путь!):
            // options.setBinary("C:\\Users\\ZakharovaVF\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe");

            WebDriver driver = new ChromeDriver(options);
            setUpDriverTimeoutsAndWindow(driver);

            // Яндекс.Браузер также поддерживает CDP, поэтому скрытие webdriver работает
            ((ChromeDriver) driver).executeCdpCommand("Page.addScriptToEvaluateOnNewDocument", Map.of(
                    "source", "Object.defineProperty(navigator, 'webdriver', {get: () => undefined})"
            ));

            return driver;

        } else {
            throw new IllegalArgumentException("Unsupported browser: " + browser + ". Supported: chrome, yandex");
        }
    }

    private static void configureCommonOptions(ChromeOptions options) {
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--remote-allow-origins=*");
        options.setExperimentalOption("useAutomationExtension", false);
        options.setExperimentalOption("excludeSwitches", List.of("enable-automation"));
    }

    private static void setUpDriverTimeoutsAndWindow(WebDriver driver) {
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }
}