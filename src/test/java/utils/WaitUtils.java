package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

    public static void waitForAppLoad(WebDriver driver) {
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(d -> {
                    // Ждём, пока исчезнет заглушка React
                    return driver.findElements(
                            By.xpath("//*[text()='You need to enable JavaScript to run this app.']")
                    ).isEmpty();
                });
    }
}