package com.nttdata.steps;

import com.nttdata.page.ProductoPage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PrecioProductoSteps {
    private WebDriver driver;
    private double resultadoesperado;
    private double precioenelpopup;


    public PrecioProductoSteps(WebDriver driver){
        this.driver = driver;
    }

    public void UbicarPopup(){
        WebDriverWait espera = new WebDriverWait(driver, Duration.ofSeconds(10));
        espera.until(
                ExpectedConditions.visibilityOfElementLocated(ProductoPage.PopupConfirmacionCarrito)
        );
    }

    public void UbicarMensajedeConfirmacion(){
        String confirmacion = driver.findElement(ProductoPage.MensajeCorrectoCarrito).getText();
        System.out.println("Se encontro el mensaje de confirmacion en el popup: "+ confirmacion );
    }

    public void ValidarProducto(){
        String ProductoColocado = driver.findElement(ProductoPage.ProductoenCarrito).getText();
        System.out.println("Comparacion de Productos Colocado Y Seleccionado (No importan Mayusculas): " + ProductoColocado + " = "+ ProductoPage.productoSeleccionado);
        Assertions.assertTrue(ProductoColocado.equalsIgnoreCase(ProductoPage.productoSeleccionado));
    }

    public void ValidarCantidad(){
        String CandidadColocada = driver.findElement(ProductoPage.CantidadColocada).getText();
        System.out.println("Cantidad colocada en el input :" + CandidadColocada);
        //Convierte el valor int a String para compararlo con el texto del input
        Assertions.assertEquals(String.valueOf(ProductoPage.cantidadAgregada), CandidadColocada);
    }

    public void PrecioEsperado(){
        WebElement precioubicadopagina = driver.findElement(ProductoPage.PrecioProducto);
        System.out.println("Precio del producto: " + precioubicadopagina.getText());

        String preciocontenido = precioubicadopagina.getAttribute("content");
        double precio = Double.parseDouble(preciocontenido);

        this.resultadoesperado = precio * ProductoPage.cantidadAgregada;
        System.out.println("Precio del total esperado: S/ "+resultadoesperado);

    }

    public void PrecioenPopup(){
        String precioubicadopopup = driver.findElement(ProductoPage.PrecioenPopup).getText();
        System.out.println("Precio del total en el popup: " + precioubicadopopup);

        String preciopuro = precioubicadopopup.replaceAll("[^\\d.]", "");
        this.precioenelpopup = Double.parseDouble(preciopuro);


    }

    public void ValidarCalculoCorrecto(){
        if (resultadoesperado == precioenelpopup) {
            System.out.println("El calculo del total en el Popup es correcto. Resultado esperado: "+"S/." + resultadoesperado +", obtenido: "+"S/."+ precioenelpopup);
        } else {
            System.out.println("El cálculo del total en el Popup es incorrecto. Resultado esperado: "+"S/." + resultadoesperado +", obtenido: "+"S/."+ precioenelpopup);
        }

        Assertions.assertEquals(resultadoesperado, precioenelpopup, 0.01);
    }



}




