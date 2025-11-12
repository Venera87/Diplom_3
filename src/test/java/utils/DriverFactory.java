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

            ((ChromeDriver) driver).executeCdpCommand("Page.addScriptToEvaluateOnNewDocument", Map.of(
                    "source", "Object.defineProperty(navigator, 'webdriver', {get: () => undefined})"
            ));

            return driver;

        } else if ("yandex".equalsIgnoreCase(browser)) {
            ChromeOptions options = new ChromeOptions();
            configureCommonOptions(options);

            String yandexBinary = System.getProperty("yandex.binary");
            if (yandexBinary == null || yandexBinary.isEmpty()) {
                throw new IllegalStateException(
                        "Для запуска Яндекс.Браузера укажите путь через: -Dyandex.binary=\"C:\\path\\to\\browser.exe\""
                );
            }
            options.setBinary(yandexBinary);

            WebDriver driver = new ChromeDriver(options);
            setUpDriverTimeoutsAndWindow(driver);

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