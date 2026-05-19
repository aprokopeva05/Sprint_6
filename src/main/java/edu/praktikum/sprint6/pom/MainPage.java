package edu.praktikum.sprint6.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private final String URL = "https://qa-scooter.praktikum-services.ru/";
    private final WebDriver webDriver;
    private final WebDriverWait wait;

    // Для теста OrderStatusTest
    private final By statusButton = By.xpath("//button[text()='Статус заказа']");
    private final By statusInput = By.xpath("//input[contains(@class, 'Header_Input__xIoUq')]");
    private final By goButton = By.xpath("//button[text()='Go!']");
    private final By notFoundMessage = By.xpath("//img[@alt='Not found']");

    // Для теста OrderScooterTest
    private final By topOrderButton = By.xpath("//button[contains(@class, 'Button_Button') and text()='Заказать']");
    private final By bottomOrderButton = By.xpath("//div[contains(@class, 'Home_ThirdPart')]//button[text()='Заказать']");

    // Для cookie баннера
    private final By cookieButton = By.xpath("//button[text()='да все привыкли']");

    public MainPage(WebDriver webDriver) {
        this.webDriver = webDriver;
        this.wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
    }

    public MainPage open() {
        webDriver.get(URL);
        closeCookieBanner();
        return this;
    }

    private void closeCookieBanner() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(cookieButton)).click();
        } catch (Exception e) {
            // Баннера нет, продолжаем
        }
    }

    // Методы для теста OrderStatusTest
    public MainPage clickStatusButton() {
        wait.until(ExpectedConditions.elementToBeClickable(statusButton)).click();
        return this;
    }

    public MainPage enterText(String text) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(statusInput)).sendKeys(text);
        return this;
    }

    public MainPage clickGoButton() {
        wait.until(ExpectedConditions.elementToBeClickable(goButton)).click();
        return this;
    }

    public boolean notFoundMessageIsShown() {
        return webDriver.findElements(notFoundMessage).size() == 1;
    }

    // Метод для теста AccordionQuestionTest
    public MainPage clickAccordionQuestion(int index) {
        By questionButton = By.xpath(String.format("//div[@id='accordion__heading-%d']", index));
        wait.until(ExpectedConditions.elementToBeClickable(questionButton)).click();
        return this;
    }

    public String getAccordionAnswerText(int index) {
        By answerLocator = By.xpath(String.format("//div[@id='accordion__panel-%d']/p", index));
        WebElement answer = wait.until(ExpectedConditions.visibilityOfElementLocated(answerLocator));
        return answer.getText();
    }

    // Методы для теста OrderScooterTest
    public MainPage clickTopOrderButton() {
        wait.until(ExpectedConditions.elementToBeClickable(topOrderButton)).click();
        return this;
    }

    public MainPage clickBottomOrderButton() {
        wait.until(ExpectedConditions.elementToBeClickable(bottomOrderButton)).click();
        return this;
    }
}