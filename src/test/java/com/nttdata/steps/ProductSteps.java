package com.nttdata.steps;

import com.nttdata.page.StorePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductSteps {

    private WebDriver driver;
    private StorePage storePage;
    private WebDriverWait wait;

    public ProductSteps(WebDriver driver) {
        this.driver = driver;
        this.storePage = PageFactory.initElements(driver, StorePage.class);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Espera explícita
    }

    public void navegarACategoria() {
        wait.until(ExpectedConditions.elementToBeClickable(storePage.categoriaClothes)).click();
        wait.until(ExpectedConditions.elementToBeClickable(storePage.subcategoriaMen)).click();
    }

    public void seleccionarPrimerProducto() {
        storePage.primerProducto.click();
    }

    public void agregarUnidades(int cantidad) {
        wait.until(ExpectedConditions.elementToBeClickable(storePage.botonIncrementarCantidad));

        int clicsNecesarios = cantidad - 1;

        for(int i = 0; i < clicsNecesarios; i++) {
            storePage.botonIncrementarCantidad.click();
        }
        storePage.botonAgregarCarrito.click();
    }

    public String obtenerConfirmacion() {
        wait.until(ExpectedConditions.visibilityOf(storePage.mensajeConfirmacion));
        return storePage.mensajeConfirmacion.getText();
    }
    public double obtenerPrecioUnitario() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(storePage.precioUnitarioPopup));
        String precioTexto = storePage.precioUnitarioPopup.getText();
        String precioLimpio = precioTexto.replace("S/", "").replace("$", "").trim();

        return Double.parseDouble(precioLimpio);
    }

    public double obtenerTotalPopup() {
        wait.until(ExpectedConditions.visibilityOf(storePage.montoTotalPopup));
        String totalTexto = storePage.montoTotalPopup.getText();
        String totalLimpio = totalTexto.replaceAll("[^0-9.,]", "").trim();
        return Double.parseDouble(totalLimpio);
    }
    public void darClickEnFinalizarCompra() {
        // Usamos el localizador que definimos en StorePage
        storePage.botonFinalizarCompra.click();
    }
    public double obtenerPrecioUnitarioCarrito() {
        wait.until(ExpectedConditions.visibilityOf(storePage.precioUnitarioCarrito));
        String texto = storePage.precioUnitarioCarrito.getText();
        return Double.parseDouble(texto.replaceAll("[^0-9.,]", "").trim());
    }
    public double obtenerTotalCarrito() {
        wait.until(ExpectedConditions.visibilityOf(storePage.montoTotalCarrito));
        String texto = storePage.montoTotalCarrito.getText();
        return Double.parseDouble(texto.replaceAll("[^0-9.,]", "").trim());
    }
}