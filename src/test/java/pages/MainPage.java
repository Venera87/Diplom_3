package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // === Главная страница ===
    private final By loginButtonOnMain = By.xpath("//button[text()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath("//p[text()='Личный Кабинет']");
    private final By constructorButton = By.xpath("//p[text()='Конструктор']");
    private final By logo = By.cssSelector("div.AppHeader_header__logo__2D0X2 a");

    // === Конструктор ===
    private final By bunsTab = By.xpath("//span[text()='Булки']/ancestor::div[contains(@class, 'tab_tab_')]");
    private final By saucesTab = By.xpath("//span[text()='Соусы']/ancestor::div[contains(@class, 'tab_tab_')]");
    private final By fillingsTab = By.xpath("//span[text()='Начинки']/ancestor::div[contains(@class, 'tab_tab_')]");

    // === Модальное окно (вход / регистрация) ===
    private final By emailField = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By passwordField = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private final By loginButtonInModal = By.xpath("//button[text()='Войти']");
    private final By registerLinkInModal = By.xpath("//a[text()='Зарегистрироваться']");

    private static final String ACTIVE_TAB_CLASS = "tab_tab_type_current";

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // === Ожидание главной страницы ===
    @Step("Ожидание загрузки главной страницы")
    public void waitForMainPage() {
        new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.or(
                        ExpectedConditions.invisibilityOfElementLocated(By.tagName("noscript")),
                        ExpectedConditions.visibilityOfElementLocated(bunsTab)
                ));

        // И дополнительно — кликабельность кнопки "Личный Кабинет"
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton));
    }
    // === Навигация ===
    @Step("Нажать 'Войти в аккаунт'")
    public void openLoginPage() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButtonOnMain)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
    }

    @Step("Нажать 'Личный Кабинет'")
    public void clickPersonalAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton)).click();
    }

    @Step("Нажать 'Конструктор'")
    public void clickConstructor() {
        wait.until(ExpectedConditions.elementToBeClickable(constructorButton)).click();
    }

    @Step("Нажать логотип")
    public void clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(logo)).click();
    }

    // === Работа с модальным окном входа ===
    @Step("Ввести email")
    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
    }

    @Step("Ввести пароль")
    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
    }

    @Step("Нажать 'Войти' и дождаться перехода в ЛК")
    public void submitLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButtonInModal)).click();
        wait.until(ExpectedConditions.urlContains("/account"));
    }

    @Step("Полный вход с главной страницы")
    public void login(String email, String password) {
        openLoginPage();
        enterEmail(email);
        enterPassword(password);
        submitLogin();
    }

    // === Работа с регистрацией ===

    @Step("Нажать ссылку 'Зарегистрироваться' в модальном окне")
    public void clickRegisterLink() {
        wait.until(ExpectedConditions.elementToBeClickable(registerLinkInModal)).click();

        // ДОБАВЬТЕ ЭТОТ КОД:
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@placeholder='Имя']")
                ));
    }

    // === Вкладки конструктора ===
    @Step("Кликнуть по вкладке 'Булки'")
    public void clickBunsTab() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(bunsTab));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    @Step("Кликнуть по вкладке 'Соусы'")
    public void clickSaucesTab() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(saucesTab));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    @Step("Кликнуть по вкладке 'Начинки'")
    public void clickFillingsTab() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(fillingsTab));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    // === Проверки активности вкладок ===
    @Step("Проверить, что вкладка 'Булки' активна")
    public boolean isBunsTabActive() {
        WebElement tab = driver.findElement(bunsTab);
        wait.until(ExpectedConditions.attributeContains(tab, "class", ACTIVE_TAB_CLASS));
        return tab.getAttribute("class").contains(ACTIVE_TAB_CLASS);
    }

    @Step("Проверить, что вкладка 'Соусы' активна")
    public boolean isSaucesTabActive() {
        WebElement tab = driver.findElement(saucesTab);
        wait.until(ExpectedConditions.attributeContains(tab, "class", ACTIVE_TAB_CLASS));
        return tab.getAttribute("class").contains(ACTIVE_TAB_CLASS);
    }

    @Step("Проверить, что вкладка 'Начинки' активна")
    public boolean isFillingsTabActive() {
        WebElement tab = driver.findElement(fillingsTab);
        wait.until(ExpectedConditions.attributeContains(tab, "class", ACTIVE_TAB_CLASS));
        return tab.getAttribute("class").contains(ACTIVE_TAB_CLASS);
    }
}