package com.nttdata.stepdefinition;

import com.nttdata.core.DriverManager;
import com.nttdata.page.LoginPage;
import com.nttdata.steps.LoginSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class LoginStepDefinition {

    private WebDriver driver;
    private LoginSteps loginSteps;
    private LoginPage loginPage;

    public LoginStepDefinition() {
        this.driver = DriverManager.getDriver();
    }

    @Given("estoy en la página de la tienda")
    public void estoy_en_la_página_de_la_tienda() {
        driver.get("https://qalab.bensg.com/store");

        // Limpiar cookies (Para que el Escenario 2 no encuentre la sesión del Escenario 1)
        driver.manage().deleteAllCookies();
        driver.navigate().refresh();

        loginSteps = new LoginSteps(driver);
    }

    @And("me logueo con mi usuario {string} y clave {string}")
    public void me_logueo_con_mi_usuario_y_clave(String usuario, String clave) {
        loginPage = PageFactory.initElements(driver, LoginPage.class);
        loginSteps = new LoginSteps(driver);
        loginPage.botonIrALogin.click();
        loginSteps.escribirUsuario(usuario);
        loginSteps.escribirClave(clave);
        loginSteps.darClickEnLogin();
    }
    @Then("valido que aparezca un error de autenticación")
    public void valido_que_aparezca_un_error_de_autenticación() {
        String mensaje = loginSteps.obtenerMensajeError();
        // Validamos que el mensaje sea el esperado por la tienda
        Assert.assertTrue("No se mostró el error de login", mensaje.contains("Error de autenticación") || mensaje.contains("Authentication failed"));
    }
}