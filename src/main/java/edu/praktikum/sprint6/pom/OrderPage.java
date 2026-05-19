package edu.praktikum.sprint6.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OrderPage {

    private final WebDriver webDriver;
    private final WebDriverWait wait;

    // Локаторы для первой формы (заказчик)
    private final By nameInput = By.xpath("//input[@placeholder='* Имя']");
    private final By lastNameInput = By.xpath("//input[@placeholder='* Фамилия']");
    private final By addressInput = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By metroStationInput = By.xpath("//input[@placeholder='* Станция метро']");
    private final By phoneInput = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    private final By nextButton = By.xpath("//button[text()='Далее']");

    // Локаторы для второй формы (аренда)
    private final By deliveryDateInput = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private final By rentalPeriodDropdown = By.xpath("//div[contains(@class, 'Dropdown-control')]");
    private final By commentInput = By.xpath("//input[@placeholder='Комментарий для курьера']");
    private final By orderButton = By.xpath("//div[contains(@class, 'Order_Buttons')]/button[text()='Заказать']");
    private final By confirmButton = By.xpath("//button[text()='Да']");
    private final By successMessage = By.xpath("//div[contains(@class, 'Order_ModalHeader') and contains(text(), 'Заказ оформлен')]");

    public OrderPage(WebDriver webDriver) {
        this.webDriver = webDriver;
        this.wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
    }

    // Метод для получения локатора станции метро по имени
    private By getMetroOptionLocator(String metroStation) {
        return By.xpath(String.format("//div[text()='%s']", metroStation));
    }

    // Метод для получения локатора периода аренды
    private By getRentalPeriodLocator(String rentalPeriod) {
        return By.xpath(String.format("//div[contains(@class, 'Dropdown-option') and text()='%s']", rentalPeriod));
    }

    // Метод для получения локатора цвета самоката
    private By getColorCheckboxLocator(String color) {
        return By.xpath(String.format("//input[@id='%s']", color));
    }

    public OrderPage fillOrderForm(String name, String lastName, String address, String metroStation, String phone) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput)).sendKeys(name);
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameInput)).sendKeys(lastName);
        wait.until(ExpectedConditions.visibilityOfElementLocated(addressInput)).sendKeys(address);

        wait.until(ExpectedConditions.elementToBeClickable(metroStationInput)).click();
        wait.until(ExpectedConditions.elementToBeClickable(getMetroOptionLocator(metroStation))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(phoneInput)).sendKeys(phone);
        return this;
    }

    public OrderPage clickNextButton() {
        wait.until(ExpectedConditions.elementToBeClickable(nextButton)).click();
        return this;
    }

    public OrderPage fillRentalForm(String deliveryDate, String rentalPeriod, String color, String comment) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(deliveryDateInput)).sendKeys(deliveryDate);
        webDriver.findElement(deliveryDateInput).sendKeys(Keys.ENTER);

        wait.until(ExpectedConditions.elementToBeClickable(rentalPeriodDropdown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(getRentalPeriodLocator(rentalPeriod))).click();
        wait.until(ExpectedConditions.elementToBeClickable(getColorCheckboxLocator(color))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(commentInput)).sendKeys(comment);
        return this;
    }

    public OrderPage clickOrderButton() {
        wait.until(ExpectedConditions.elementToBeClickable(orderButton)).click();
        return this;
    }

    public OrderPage clickConfirmButton() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmButton)).click();
        return this;
    }

    public boolean isOrderSuccessMessageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).isDisplayed();
    }
}