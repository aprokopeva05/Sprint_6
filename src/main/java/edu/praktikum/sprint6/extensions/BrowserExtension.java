package edu.praktikum.sprint6.extensions;

import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class BrowserExtension implements BeforeEachCallback, AfterEachCallback, TestWatcher {

    private WebDriver webDriver;

    @Override
    public void beforeEach(ExtensionContext context) {
        webDriver = new ChromeDriver();
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
    }

    @Override
    public void afterEach(ExtensionContext context) {
        webDriver.quit();
    }

    public WebDriver getWebDriver() {
        return webDriver;
    }
}
