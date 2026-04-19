package ru.yandex.praktikum.pageobject;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // ===== Первая страница =====

    private By firstName = By.xpath("//input[@placeholder='* Имя']");
    private By lastName = By.xpath("//input[@placeholder='* Фамилия']");
    private By address = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private By metroStation = By.xpath("//input[@placeholder='* Станция метро']");
    private By phone = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    private By nextButton = By.xpath("//button[text()='Далее']");

    // ===== Вторая страница =====

    private By date = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private By rentalPeriod = By.xpath("//div[@class='Dropdown-placeholder']");
    private By colorBlack = By.id("black");
    private By comment = By.xpath("//input[@placeholder='Комментарий для курьера']");
    private By orderButton = By.xpath("(//button[text()='Заказать'])[2]");

    // ===== МОДАЛКА =====

    private By confirmYesButton = By.xpath("//button[text()='Да']");

    // ===== УСПЕХ =====

    private By orderSuccessPopup = By.xpath("//*[contains(text(),'Заказ оформлен')]");

    // =========================
    // ПЕРВАЯ СТРАНИЦА
    // =========================

    public void setFirstName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys(name);
    }

    public void setLastName(String surname) {
        driver.findElement(lastName).sendKeys(surname);
    }

    public void setAddress(String addr) {
        driver.findElement(address).sendKeys(addr);
    }

    public void selectMetroStation(String stationName) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(metroStation));
        input.click();
        input.sendKeys(stationName);
        input.sendKeys(Keys.ARROW_DOWN, Keys.ENTER);
    }

    public void setPhone(String number) {
        driver.findElement(phone).sendKeys(number);
    }

    public void clickNext() {
        wait.until(ExpectedConditions.elementToBeClickable(nextButton)).click();
    }

    // =========================
    // ВТОРАЯ СТРАНИЦА
    // =========================

    public void setDate(String dateValue) {
        WebElement dateInput = wait.until(ExpectedConditions.elementToBeClickable(date));
        dateInput.click();
        dateInput.clear();
        dateInput.sendKeys(dateValue);
        dateInput.sendKeys(Keys.ENTER);
    }

    public void selectRentalPeriod(String period) {
        driver.findElement(rentalPeriod).click();

        By option = By.xpath("//div[contains(@class,'Dropdown-option') and text()='" + period + "']");
        wait.until(ExpectedConditions.elementToBeClickable(option)).click();
    }

    public void chooseColorBlack() {
        wait.until(ExpectedConditions.elementToBeClickable(colorBlack)).click();
    }

    public void setComment(String text) {
        driver.findElement(comment).sendKeys(text);
    }

    public void clickOrder() {
        WebElement btn = wait.until(
                ExpectedConditions.elementToBeClickable(orderButton)
        );
        btn.click();

        // ждём появления кнопки "Да"
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmYesButton));
    }

    // =========================
    // ПОДТВЕРЖДЕНИЕ ЗАКАЗА
    // =========================

    public void confirmOrder() {
        WebElement yesBtn = wait.until(
                ExpectedConditions.elementToBeClickable(confirmYesButton)
        );

        yesBtn.click();

        // ждём исчезновения модалки
        wait.until(ExpectedConditions.invisibilityOfElementLocated(confirmYesButton));
    }

    // =========================
    // ПРОВЕРКА УСПЕХА
    // =========================

    public boolean isOrderSuccessDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(orderSuccessPopup)
        ).isDisplayed();
    }
}