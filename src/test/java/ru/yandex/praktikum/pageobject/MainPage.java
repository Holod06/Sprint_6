package ru.yandex.praktikum.pageobject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;

public class MainPage {

    private WebDriver driver;

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    // URL главной страницы
    public static final String URL = "https://qa-scooter.education-services.ru/";

    // Открыть страницу
    public void open() {
        driver.get(URL);
    }

    // Кнопка "Заказать" сверху
    private By orderButtonTop = By.xpath(
            "//button[contains(@class,'Button_Button') and not(contains(@class,'Button_Middle'))]"
    );

    // Кнопка "Заказать" снизу
    private By orderButtonBottom = By.xpath(
            "//button[contains(@class,'Button_Middle')]"
    );

    public void clickOrderTop() {
        driver.findElement(orderButtonTop).click();
    }

    public void clickOrderBottom() {
        driver.findElement(orderButtonBottom).click();
    }

    // ===== FAQ =====

    public void clickQuestion(int index) {
        By question = By.id("accordion__heading-" + index);
        scrollToElement(question);
        driver.findElement(question).click();
    }

    public String getAnswerText(int index) {
        By answer = By.id("accordion__panel-" + index);
        return driver.findElement(answer).getText();
    }

    // Скролл
    public void scrollToElement(By element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView();", driver.findElement(element));
    }
}