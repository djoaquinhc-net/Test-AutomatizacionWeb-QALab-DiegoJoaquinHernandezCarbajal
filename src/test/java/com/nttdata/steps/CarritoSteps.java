package com.nttdata.steps;

import com.nttdata.page.CarritoPage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CarritoSteps {
    private WebDriver driver;
    private String titulo;
     double preciounitariocarrito;
     double cantidadcarrito;
     double calculototalcarrito;
     double precioenelcarrito;

    public CarritoSteps(WebDriver driver) {
        this.driver = driver;
    }

    public void Extraertitulo() {
        System.out.println("Se espera en el titulo la palabra 'Carrito'.");
        this.titulo = driver.getTitle();
        System.out.println("Actual titulo en la Pagina: " + titulo);
    }

    public void ValidarTitulodePaginaCarrito(){
        Assertions.assertEquals("Carrito",titulo);
        System.out.println("El titulo coincide con el esperado.");
    }

    public void CalculoenPaginaCarrito(){
        String preciounitariocarrito = driver.findElement(CarritoPage.PrecioUnitarioPaginaCarrito).getText();
        System.out.println("Precio del producto: "+ preciounitariocarrito);

        String preciounitariopuro = preciounitariocarrito.replaceAll("[^\\d.]", "");
        this.preciounitariocarrito = Double.parseDouble(preciounitariopuro);

        String cantidadarticulocarrito = driver.findElement(CarritoPage.CantidadArticuloPaginaCarrito).getText();
        System.out.println("Cantidad de articulos (En este caso): "+ cantidadarticulocarrito);
        String cantidadcarritopuro = cantidadarticulocarrito.replaceAll("[^\\d.]", "");

        this.cantidadcarrito = Double.parseDouble(cantidadcarritopuro);

        this.calculototalcarrito = this.preciounitariocarrito * this.cantidadcarrito;

    }

    public void PrecioenPaginaCarrito() {
        String preciototalcarrito = driver.findElement(CarritoPage.PrecioTotalPaginaCarrito).getText();
        System.out.println("Precio total en el Carrito: "+ preciototalcarrito);

        String preciototalpuro = preciototalcarrito.replaceAll("[^\\d.]", "");
        this.precioenelcarrito = Double.parseDouble(preciototalpuro);

        if (calculototalcarrito == precioenelcarrito) {
            System.out.println("El calculo del total en el carrito es correcto. Resultado esperado: " +"S/." + calculototalcarrito +", obtenido: " +"S/." + precioenelcarrito);
        } else {
            System.out.println("El cálculo del total en el carrito  es incorrecto. Resultado esperado: "+"S/." + calculototalcarrito +", obtenido: "+"S/." + precioenelcarrito);
        }

        Assertions.assertEquals(calculototalcarrito, precioenelcarrito, 0.01);
    }

}
