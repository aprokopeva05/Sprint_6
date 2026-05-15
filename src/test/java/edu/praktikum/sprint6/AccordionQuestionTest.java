package edu.praktikum.sprint6;

import edu.praktikum.sprint6.extensions.BrowserExtension;
import edu.praktikum.sprint6.pom.MainPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AccordionQuestionTest {

    @RegisterExtension
    static BrowserExtension browserExtension = new BrowserExtension();

    @Test
    public void accordionFirstQuestionTest() throws InterruptedException {
        var webDriver = browserExtension.getWebDriver();
        MainPage mainPage = new MainPage(webDriver);

        mainPage.open();

        // Закрываем cookie баннер
        Thread.sleep(500);
        try {
            webDriver.findElement(By.xpath("//button[text()='да все привыкли']")).click();
            Thread.sleep(300);
        } catch (Exception e) {
            // Баннера нет, продолжаем
        }

        mainPage.clickAccordionQuestion(0);

        String expectedText = "Сутки — 400 рублей. Оплата курьеру — наличными или картой.";
        String actualText = mainPage.getAccordionAnswerText(0);

        assertEquals(expectedText, actualText);
    }
}