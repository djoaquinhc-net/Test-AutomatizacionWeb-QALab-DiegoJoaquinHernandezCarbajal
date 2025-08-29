package com.nttdata.page;

import org.openqa.selenium.By;

public class CarritoPage {
    public static By PrecioTotalPaginaCarrito = By.cssSelector("#main > div > div.cart-grid-right.col-lg-4 > div.card.cart-summary > div.cart-detailed-totals.js-cart-detailed-totals > div.card-block.cart-summary-totals.js-cart-summary-totals > div.cart-summary-line.cart-total > span.value");
    public static By PrecioUnitarioPaginaCarrito = By.cssSelector("#main > div > div.cart-grid-body.col-lg-8 > div > div.cart-overview.js-cart > ul > li > div > div.product-line-grid-body.col-md-4.col-xs-8 > div.product-line-info.product-price.h5.has-discount > div.current-price > span");
    public static By CantidadArticuloPaginaCarrito = By.cssSelector("#cart-subtotal-products > span.label.js-subtotal");

}
