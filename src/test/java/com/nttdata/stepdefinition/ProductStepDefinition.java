package com.nttdata.stepdefinition;

import com.nttdata.core.DriverManager;
import com.nttdata.steps.ProductSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class ProductStepDefinition {

    private WebDriver driver;
    private ProductSteps productSteps;
    private int cantidadRecibida;

    public ProductStepDefinition() {
        this.driver = DriverManager.getDriver();
    }

    @When("navego a la categoria {string} y subcategoria {string}")
    public void navego_a_la_categoria_y_subcategoria(String categoria, String subcategoria) {
        productSteps = new ProductSteps(driver);
        productSteps.navegarACategoria();
    }

    @And("agrego {int} unidades del primer producto al carrito")
    public void agrego_unidades_del_primer_producto_al_carrito(int cantidad) {
        this.cantidadRecibida = cantidad;
        productSteps.seleccionarPrimerProducto();
        productSteps.agregarUnidades(cantidad);
    }

    @Then("valido en el popup la confirmación del producto agregado")
    public void valido_en_el_popup_la_confirmacion_del_producto_agregado() {
        String mensaje = productSteps.obtenerConfirmacion();
        Assert.assertTrue("El mensaje no contiene el texto esperado", mensaje.contains("Producto añadido correctamente"));
    }

    @And("valido en el popup que el monto total sea calculado correctamente")
    public void valido_en_el_popup_que_el_monto_total_sea_calculado_correctamente() {
        double precioUnitario = productSteps.obtenerPrecioUnitario();
        double totalEsperado = precioUnitario * cantidadRecibida;
        double totalReal = productSteps.obtenerTotalPopup();

        Assert.assertEquals("Error: Precio unitario (" + precioUnitario + ") x " + cantidadRecibida + " no coincide con el total del popup",
                totalEsperado, totalReal, 0.01);
    }

    @When("finalizo la compra")
    public void finalizo_la_compra() {
        productSteps.darClickEnFinalizarCompra();
    }

    @Then("valido el titulo de la pagina del carrito")
    public void valido_el_titulo_de_la_pagina_del_carrito() {
        String titulo = driver.getTitle();
        Assert.assertTrue("Título incorrecto: " + titulo, titulo.contains("Carrito") || titulo.contains("Cart"));
    }

    @And("vuelvo a validar el calculo de precios en el carrito")
    public void vuelvo_a_validar_el_calculo_de_precios_en_el_carrito() {
        double precioUnitario = productSteps.obtenerPrecioUnitarioCarrito();
        double totalEsperado = precioUnitario * cantidadRecibida;
        double totalReal = productSteps.obtenerTotalCarrito();

        Assert.assertEquals("El cálculo en la página del carrito es incorrecto", totalEsperado, totalReal, 0.01);
    }
    @Then("la automatización debe fallar al no encontrar la categoría")
    public void la_automatización_debe_fallar_al_no_encontrar_la_categoría() {
        Assert.fail("El test debería haber fallado al no encontrar la categoría Autos");
    }
}