package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class FirstTest {

    @ParameterizedTest
    @CsvSource({
            "Иван, Иванов, validmail679@mail.ru, 6739DjkI!l, positive",
            "Иван, 1236, validmail62@mail.ru, 6739DjkI!l, negative",
            "Иван, Иванов, validmail75@mail.ru, 1234887761, negative"
    })
    void test(String firstnameValue, String lastnameValue, String emailValue, String passwordValue, String isPositive) {
        System.setProperty("webdriver.chromedriver.driver", "/home/nikita/IdeaProjects/test-cases/src/test/resources/chromedriver");

        WebDriver webDriver = new ChromeDriver();
        webDriver.manage().window().maximize();
        webDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        webDriver.get("http://217.74.37.176/?route=account/register&language=ru-ru");

        WebElement firstname = webDriver.findElement(By.xpath("//input[@name='firstname']"));
        firstname.sendKeys(firstnameValue);
        Assertions.assertEquals(firstnameValue, firstname.getAttribute("value"), "Имя не ввелось");

        WebElement lastname = webDriver.findElement(By.xpath("//input[@name='lastname']"));
        lastname.sendKeys(lastnameValue);
        Assertions.assertEquals(lastnameValue, lastname.getAttribute("value"), "Фамилия не ввелась");

        WebElement email = webDriver.findElement(By.xpath("//input[@name='email']"));
        email.sendKeys(emailValue);
        Assertions.assertEquals(emailValue, email.getAttribute("value"), "Почта не ввелась");

        WebElement password = webDriver.findElement(By.xpath("//input[@name='password']"));
        password.sendKeys(passwordValue);
        Assertions.assertEquals(passwordValue, password.getAttribute("value"), "Пароль не ввелся");

        WebElement newsletter = webDriver.findElement(By.xpath("//input[@id='input-newsletter']"));
        newsletter.click();
        Assertions.assertTrue(newsletter.isSelected(), "Переключатель не нажат");

        WebElement agree = webDriver.findElement(By.xpath("//input[@name='agree']"));
        agree.click();
        Assertions.assertTrue(agree.isSelected(), "Переключатель не нажат");

        WebElement nextbutton = webDriver.findElement(By.xpath("//button[@class='btn btn-primary']"));
        nextbutton.click();
        if (isPositive.equals("positive")) {
            WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.urlContains("success"));
            Assertions.assertTrue(webDriver.getCurrentUrl().contains("success"), "Регистрация не удалась");
        }
        else {
            WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
            WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".invalid-feedback.d-block")));
            Assertions.assertTrue(error.isDisplayed(), "Регистрация прошла с неверными полями");
        }

        webDriver.quit();

    }

}
