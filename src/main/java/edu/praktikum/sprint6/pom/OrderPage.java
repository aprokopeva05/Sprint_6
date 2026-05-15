package edu.praktikum.sprint6.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OrderPage {

    private final WebDriver webDriver;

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
    }

    public OrderPage fillOrderForm(String name, String lastName, String address, String metroStation, String phone) throws InterruptedException {
        webDriver.findElement(nameInput).sendKeys(name);
        webDriver.findElement(lastNameInput).sendKeys(lastName);
        webDriver.findElement(addressInput).sendKeys(address);

        webDriver.findElement(metroStationInput).click();
        Thread.sleep(500);
        By metroOption = By.xpath(String.format("//div[text()='%s']", metroStation));
        webDriver.findElement(metroOption).click();

        webDriver.findElement(phoneInput).sendKeys(phone);
        return this;
    }

    public OrderPage clickNextButton() {
        webDriver.findElement(nextButton).click();
        return this;
    }

    public OrderPage fillRentalForm(String deliveryDate, String rentalPeriod, String color, String comment) throws InterruptedException {
        // Заполнение даты
        webDriver.findElement(deliveryDateInput).sendKeys(deliveryDate);
        Thread.sleep(500);

        // Нажать Enter для закрытия календаря
        webDriver.findElement(deliveryDateInput).sendKeys(org.openqa.selenium.Keys.ENTER);
        Thread.sleep(500);

        // Выбор периода аренды
        webDriver.findElement(rentalPeriodDropdown).click();
        Thread.sleep(500);

        By periodOption = By.xpath(String.format("//div[contains(@class, 'Dropdown-option') and text()='%s']", rentalPeriod));
        webDriver.findElement(periodOption).click();
        Thread.sleep(500);

        // Выбор цвета
        By colorCheckbox = By.xpath(String.format("//input[@id='%s']", color));
        webDriver.findElement(colorCheckbox).click();
        Thread.sleep(500);

        webDriver.findElement(commentInput).sendKeys(comment);
        return this;
    }

    public OrderPage clickOrderButton() throws InterruptedException {
        webDriver.findElement(orderButton).click();
        Thread.sleep(500);
        return this;
    }

    public OrderPage clickConfirmButton() {
        webDriver.findElement(confirmButton).click();
        return this;
    }

    public boolean isOrderSuccessMessageDisplayed() throws InterruptedException {
        Thread.sleep(1000);
        return webDriver.findElement(successMessage).isDisplayed();
    }
}