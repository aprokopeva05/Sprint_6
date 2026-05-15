package edu.praktikum.sprint6;

import edu.praktikum.sprint6.pom.MainPage;
import edu.praktikum.sprint6.pom.OrderPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderScooterTest {

    private WebDriver webDriver;

    @BeforeEach
    public void setUp() {
        webDriver = new ChromeDriver();
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        webDriver.manage().window().maximize();
    }

    private static Stream<Arguments> orderData() {
        return Stream.of(
                Arguments.of(
                        "Иван", "Петров", "ул. Ленина 1", "Черкизовская", "89231234567",
                        "01.01.2025", "сутки", "black", "Позвоните за час"
                ),
                Arguments.of(
                        "Мария", "Сидорова", "пр. Мира 50", "Комсомольская", "89876543210",
                        "05.01.2025", "трое суток", "grey", "Домофон не работает"
                )
        );
    }

    private void closeCookieBanner() throws InterruptedException {
        Thread.sleep(500);
        try {
            webDriver.findElement(By.xpath("//button[text()='да все привыкли']")).click();
            Thread.sleep(300);
        } catch (Exception e) {
            // Баннера нет
        }
    }

    private void clickWithScroll(By locator) throws InterruptedException {
        var element = webDriver.findElement(locator);
        ((JavascriptExecutor) webDriver).executeScript("arguments[0].scrollIntoView(true);", element);
        Thread.sleep(500);
        ((JavascriptExecutor) webDriver).executeScript("arguments[0].click();", element);
    }

    @ParameterizedTest
    @MethodSource("orderData")
    public void successOrderUsingTopButtonTest(
            String name, String lastName, String address, String metroStation, String phone,
            String deliveryDate, String rentalPeriod, String color, String comment) throws InterruptedException {

        MainPage mainPage = new MainPage(webDriver);
        OrderPage orderPage = new OrderPage(webDriver);

        mainPage.open();
        closeCookieBanner();

        clickWithScroll(By.xpath("//button[contains(@class, 'Button_Button') and text()='Заказать']"));

        orderPage.fillOrderForm(name, lastName, address, metroStation, phone)
                .clickNextButton()
                .fillRentalForm(deliveryDate, rentalPeriod, color, comment)
                .clickOrderButton()
                .clickConfirmButton();

        assertTrue(orderPage.isOrderSuccessMessageDisplayed());
    }

    @ParameterizedTest
    @MethodSource("orderData")
    public void successOrderUsingBottomButtonTest(
            String name, String lastName, String address, String metroStation, String phone,
            String deliveryDate, String rentalPeriod, String color, String comment) throws InterruptedException {

        MainPage mainPage = new MainPage(webDriver);
        OrderPage orderPage = new OrderPage(webDriver);

        mainPage.open();
        closeCookieBanner();

        clickWithScroll(By.xpath("//div[contains(@class, 'Home_ThirdPart')]//button[text()='Заказать']"));

        orderPage.fillOrderForm(name, lastName, address, metroStation, phone)
                .clickNextButton()
                .fillRentalForm(deliveryDate, rentalPeriod, color, comment)
                .clickOrderButton()
                .clickConfirmButton();

        assertTrue(orderPage.isOrderSuccessMessageDisplayed());
    }

    @AfterEach
    public void tearDown() {
        if (webDriver != null) {
            webDriver.quit();
        }
    }
}