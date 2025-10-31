package com.example;

import java.nio.file.Path;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LoginTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        // Selenium Manager will locate the correct driver binary for Chrome (Selenium 4.6+)
        ChromeOptions opts = new ChromeOptions();
        opts.addArguments("--headless=new");
        opts.addArguments("--no-sandbox");
        driver = new ChromeDriver(opts);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void shouldLoginAndRedirectToHome() throws Exception {
        Path base = Path.of("src/test/resources/web/login.html").toAbsolutePath();
        String url = base.toUri().toString();

        driver.get(url);

        driver.findElement(By.id("username")).sendKeys("user1");
        driver.findElement(By.id("password")).sendKeys("pass1");

        driver.findElement(By.id("loginButton")).click();

        Thread.sleep(500);

        String current = driver.getCurrentUrl();

        assertTrue(current.endsWith("/home.html") || current.endsWith("\\home.html"), "Should be redirected to home.html but was: " + current);
    }
}
