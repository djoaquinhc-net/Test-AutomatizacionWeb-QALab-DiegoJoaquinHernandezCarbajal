package com.nttdata.steps;

import com.nttdata.page.PaginaPrincipalPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class PaginaPrincipalSteps {
    private WebDriver driver;

    public PaginaPrincipalSteps(WebDriver driver) {
        this.driver = driver;
    }

    public void ColocarseEncimadelInputCategorias(String categoria,String Men) {
        System.out.println("Categoria buscada : " + categoria);
        By localizarclothes = PaginaPrincipalPage.categoria.get(categoria);
        WebElement elementoenespera = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions
                        .visibilityOfElementLocated(localizarclothes));

        Actions colocarmouse = new Actions(driver);
        colocarmouse.moveToElement(elementoenespera).perform();
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace(); //ESTO LO HAGO PARA LA PAUSA DEL CODIGO PARA MOSTRAR EL HOVER ENCIMA DE CLOTHES
        }
        System.out.println("Subcategoria buscada : " + Men);

    }




}
