package com.nttdata.steps;

import com.nttdata.page.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginSteps {
    private WebDriver driver;
    private LoginPage loginPage;
    private WebDriverWait wait;

    public LoginSteps(WebDriver driver) {
        this.driver = driver;
        this.loginPage = PageFactory.initElements(driver, LoginPage.class);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void escribirUsuario(String usuario) {
        wait.until(ExpectedConditions.visibilityOf(loginPage.inputEmail));
        loginPage.inputEmail.sendKeys(usuario);
    }

    public void escribirClave(String clave) {
        loginPage.inputPass.sendKeys(clave);
    }

    public void darClickEnLogin() {

        loginPage.botonLogin.click();
    }
    public String obtenerMensajeError() {
        return wait.until(ExpectedConditions.visibilityOf(loginPage.alertaErrorLogin)).getText();
    }
}
