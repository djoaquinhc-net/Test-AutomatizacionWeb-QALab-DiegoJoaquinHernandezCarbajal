package com.nttdata.page;

import org.openqa.selenium.By;

public class ProductoPage {


    public static By InputCantidadRequerida = By.id("quantity_wanted");
    public static By BotonAnadirCarrito = By.cssSelector("#add-to-cart-or-refresh > div.product-add-to-cart.js-product-add-to-cart > div > div.add > button");
    public static By PopupConfirmacionCarrito = By.id("blockcart-modal");
    public static By MensajeCorrectoCarrito = By.id("myModalLabel");

    public static int cantidadAgregada;
    public static By CantidadColocada = By.cssSelector("#blockcart-modal > div > div > div.modal-body > div > div.col-md-5.divide-right > div > div:nth-child(2) > span.product-quantity > strong");

    public static String productoSeleccionado;
    public static By ProductoSeleccionado = By.cssSelector("#main > div.row.product-container.js-product-container > div:nth-child(2) > h1");
    public static By ProductoenCarrito = By.cssSelector("#blockcart-modal > div > div > div.modal-body > div > div.col-md-5.divide-right > div > div:nth-child(2) > h6");

    public static By PrecioProducto = By.cssSelector("#main > div.row.product-container.js-product-container > div:nth-child(2) > div.product-prices.js-product-prices > div.product-price.h5.has-discount > div > span.current-price-value");
    public static By PrecioenPopup = By.cssSelector("#blockcart-modal > div > div > div.modal-body > div > div.col-md-7 > div > p.product-total > span.value");

    public static By BotonFinalizarCompra = By.cssSelector("#blockcart-modal > div > div > div.modal-body > div > div.col-md-7 > div > div > a");
}
