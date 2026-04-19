package ru.yandex.praktikum.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import ru.yandex.praktikum.pageobject.MainPage;
import ru.yandex.praktikum.pageobject.OrderPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderPageTest {

    private WebDriver driver;

    @ParameterizedTest(name = "[{index}] {0} {1} on {9}")
    @CsvSource({
            "Иван, Иванов, ул. Ленина 1, Щелковская, 79991112233, 20.05.2026, сутки, Тестовый заказ 1, chrome",
            "Иван, Иванов, ул. Ленина 1, Щелковская, 79991112233, 20.05.2026, сутки, Тестовый заказ 1, firefox",

            "Петр, Петров, ул. Мира 10, Кутузовская, 79994445566, 21.05.2026, трое суток, Тестовый заказ 2, chrome",
            "Петр, Петров, ул. Мира 10, Кутузовская, 79994445566, 21.05.2026, трое суток, Тестовый заказ 2, firefox"
    })
    public void testSuccessfulOrder(
            String firstName,
            String lastName,
            String address,
            String metro,
            String phone,
            String date,
            String period,
            String commentText,
            String browser
    ) {

        driver = createDriver(browser);

        MainPage mainPage = new MainPage(driver);
        OrderPage orderPage = new OrderPage(driver);

        mainPage.open();
        mainPage.clickOrderTop();

        orderPage.setFirstName(firstName);
        orderPage.setLastName(lastName);
        orderPage.setAddress(address);
        orderPage.selectMetroStation(metro);
        orderPage.setPhone(phone);
        orderPage.clickNext();

        orderPage.setDate(date);
        orderPage.selectRentalPeriod(period);
        orderPage.chooseColorBlack();
        orderPage.setComment(commentText);

        orderPage.clickOrder();
        orderPage.confirmOrder();

        assertTrue(orderPage.isOrderSuccessDisplayed());

        driver.quit();
    }

    private WebDriver createDriver(String browser) {

        switch (browser.toLowerCase()) {

            case "chrome":
                WebDriverManager.chromedriver().setup();
                return new ChromeDriver();

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                return new FirefoxDriver();

            default:
                throw new IllegalArgumentException("Unknown browser: " + browser);
        }
    }
}