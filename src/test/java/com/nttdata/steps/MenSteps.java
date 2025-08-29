package com.nttdata.steps;

import com.nttdata.page.MenPage;
import com.nttdata.page.ProductoPage;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MenSteps {
    private WebDriver driver;

    public MenSteps(WebDriver driver){
        this.driver = driver;
    }

    public void IngresarAlProducto(){
        driver.findElement(MenPage.PrimerProducto).click();

    }

    public void IngresarCantidadRequerida(int Cantidad){
        WebDriverWait espera = new WebDriverWait(driver, Duration.ofSeconds(10));
        espera.until(
                ExpectedConditions.visibilityOfElementLocated(ProductoPage.InputCantidadRequerida)
        );
        driver.findElement(ProductoPage.InputCantidadRequerida).sendKeys(Keys.chord(Keys.CONTROL, "a"), String.valueOf(Cantidad));
        System.out.println("Se coloco la cantidad de producto indicada.");


    }
    public void PulsarBotonAnadirCarrtio(){
        driver.findElement(ProductoPage.BotonAnadirCarrito).click();
        System.out.println("Se pulso en Añadir al carrito");
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
