package com.myfirstwebapp.demo2;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class MainPage {
public SelenideElement login_button = $x("//a[contains(text(), 'login')]");
public SelenideElement login_header = $x("//h2[contains(text(), 'Login')]");
public SelenideElement login_email = $("#email");
public SelenideElement login_password = $("#password");
public SelenideElement submit_login = $("[type = 'submit']");
public SelenideElement dbo_error = $("#dobError");

}
