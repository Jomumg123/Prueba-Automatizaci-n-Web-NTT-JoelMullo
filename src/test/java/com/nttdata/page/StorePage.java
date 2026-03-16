package com.nttdata.page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class StorePage {
    @FindBy(xpath = "//*[@id='category-3']/a")
    public WebElement categoriaClothes;

    @FindBy(xpath = "//*[@id=\"left-column\"]/div[1]/ul/li[2]/ul/li[1]/a")
    public WebElement subcategoriaMen;

    @FindBy(xpath = "//*[@id='js-product-list']/div[1]/div/article/div/div[1]/a")
    public WebElement primerProducto;

    @FindBy(id = "quantity_wanted")
    public WebElement inputCantidad;

    @FindBy(xpath = "//*[@id=\"add-to-cart-or-refresh\"]/div[2]/div/div[1]/div/span[3]/button[1]")
    public WebElement botonIncrementarCantidad;

    @FindBy(xpath = "//*[@id='add-to-cart-or-refresh']/div[2]/div/div[2]/button")
    public WebElement botonAgregarCarrito;

    @FindBy(id = "myModalLabel")
    public WebElement mensajeConfirmacion;

    @FindBy(xpath = "//*[@id=\"blockcart-modal\"]/div/div/div[2]/div/div[1]/div/div[2]/p")
    public WebElement precioUnitarioPopup;

    @FindBy(xpath = "//*[@id='blockcart-modal']/div/div/div[2]/div/div[2]/div/p[4]/span[2]")
    public WebElement montoTotalPopup;

    @FindBy(xpath = "//*[@id=\"blockcart-modal\"]/div/div/div[2]/div/div[2]/div/div/a")
    public WebElement botonFinalizarCompra;

    @FindBy(xpath = "//*[@id=\"main\"]/div/div[1]/div/div[2]/ul/li/div/div[2]/div[2]/div[2]/span")
    public WebElement precioUnitarioCarrito;

    @FindBy(xpath = "//*[@id=\"main\"]/div/div[1]/div/div[2]/ul/li/div/div[3]/div/div[2]/div/div[2]/span/strong")
    public WebElement montoTotalCarrito;

}