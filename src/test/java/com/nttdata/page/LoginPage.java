package com.nttdata.page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {
    @FindBy(xpath = "//*[@id='_desktop_user_info']/div/a")
    public WebElement botonIrALogin;

    @FindBy(id = "field-email")
    public WebElement inputEmail;

    @FindBy(id = "field-password")
    public WebElement inputPass;

    @FindBy(id = "submit-login")
    public WebElement botonLogin;

    @FindBy(xpath = "//*[@id=\"content\"]/section/div/ul/li")
    public WebElement alertaErrorLogin;
}