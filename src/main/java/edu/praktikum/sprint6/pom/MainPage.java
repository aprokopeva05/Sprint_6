package edu.praktikum.sprint6.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class MainPage {

    private final String URL = "https://qa-scooter.praktikum-services.ru/";
    private final WebDriver webDriver;

    // Для теста OrderStatusTest
    private final By statusButton = By.xpath("//button[text()='Статус заказа']");
    private final By statusInput = By.xpath("//input[contains(@class, 'Header_Input__xIoUq')]");
    private final By goButton = By.xpath("//button[text()='Go!']");
    private final By notFoundMessage = By.xpath("//img[@alt='Not found']");

    // Для теста OrderScooterTest
    private final By topOrderButton = By.xpath("//button[contains(@class, 'Button_Button') and text()='Заказать']");
    private final By bottomOrderButton = By.xpath("//div[contains(@class, 'Home_ThirdPart')]//button[text()='Заказать']");

    public MainPage(WebDriver webDriver) {
        this.webDriver = webDriver;
    }

    public MainPage open() {
        webDriver.get(URL);
        return this;
    }

    // Методы для теста OrderStatusTest
    public MainPage clickStatusButton() {
        webDriver.findElement(statusButton).click();
        return this;
    }

    public MainPage enterText(String text) {
        webDriver.findElement(statusInput).sendKeys(text);
        return this;
    }

    public MainPage clickGoButton() {
        webDriver.findElement(goButton).click();
        return this;
    }

    public boolean notFoundMessageIsShown() {
        return webDriver.findElements(notFoundMessage).size() == 1;
    }

    // Метод для теста AccordionQuestionTest
    public MainPage clickAccordionQuestion(int index) {
        By questionButton = By.xpath(String.format("//div[@id='accordion__heading-%d']", index));
        webDriver.findElement(questionButton).click();
        return this;
    }

    public String getAccordionAnswerText(int index) throws InterruptedException {
        By answerLocator = By.xpath(String.format("//div[@id='accordion__panel-%d']/p", index));
        // Простое ожидание вместо WebDriverWait
        Thread.sleep(500);
        WebElement answer = webDriver.findElement(answerLocator);
        return answer.getText();
    }

    // Методы для теста OrderScooterTest
    public MainPage clickTopOrderButton() {
        webDriver.findElement(topOrderButton).click();
        return this;
    }

    public MainPage clickBottomOrderButton() {
        webDriver.findElement(bottomOrderButton).click();
        return this;
    }
}