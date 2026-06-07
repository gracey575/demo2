package com.myfirstwebapp.demo2;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class MainPageTest {
    MainPage mainPage = new MainPage();

@BeforeAll
public static void setUpAll() {
        Configuration.browserSize = "1280x800";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

@BeforeEach
public void setUp() {
        open("https://gracey575.github.io/software-testing-training/");
    }

    @Test
    public void login_with_invalid_email() {
        mainPage.login_button.click();
        mainPage.login_header.shouldBe(visible);
        mainPage.login_email.sendKeys("Tracy Nike");
        mainPage.login_password.sendKeys("abcd1234");
        mainPage.submit_login.click();
        mainPage.submit_login.getAttribute("validationMessage")
                .contains("Please include an '@'");
    }

    @Test
    public void login_with_unregistered_email() {
        mainPage.login_button.click();
        mainPage.login_header.shouldBe(visible);
        mainPage.login_email.sendKeys("tracynike@gmail.com");
        mainPage.login_password.sendKeys("abcd1234");
        mainPage.submit_login.click();
        switchTo().alert().getText().contains("Invalid email or password");
    }

    @Test
    public void login_with_registered_email() {
        mainPage.login_button.click();
        mainPage.login_header.shouldBe(visible);
        mainPage.login_email.sendKeys("funmiabraham@gmail.com");
        mainPage.login_password.sendKeys("sssssss");
        mainPage.submit_login.click();
        switchTo().alert().getText().contains("Login successful");
    }
}
