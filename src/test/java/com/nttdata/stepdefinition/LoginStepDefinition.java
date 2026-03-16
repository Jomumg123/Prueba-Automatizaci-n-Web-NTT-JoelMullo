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
    }

    @And("me logueo con mi usuario {string} y clave {string}")
    public void me_logueo_con_mi_usuario_y_clave(String usuario, String clave) {
        // SOLUCIÓN: Inicializamos loginPage usando PageFactory
        // Esto "llena" la variable loginPage para que no sea null
        loginPage = PageFactory.initElements(driver, LoginPage.class);
        loginSteps = new LoginSteps(driver);

        // Ahora sí, primero hacemos clic en el botón de la página principal
        loginPage.botonIrALogin.click();

        // Luego procedemos con el login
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