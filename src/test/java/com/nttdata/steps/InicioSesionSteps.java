package com.nttdata.steps;

import com.nttdata.page.InicioSesionPage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class InicioSesionSteps {
    private WebDriver driver;

    //constructor
    public InicioSesionSteps(WebDriver driver){
        this.driver = driver;
    }

    public void IngresoPaginaInicio(){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(444));
        this.driver.findElement(InicioSesionPage.BotonIniciarsesion).click();
    }

    public void IngresarUsuario(String XXX){
        WebElement userInputElement = driver.findElement(InicioSesionPage.IngresarUser);
        userInputElement.sendKeys(XXX);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(444));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOfElementLocated(InicioSesionPage.botonfinallogin));


    }

    public void IngresarContrasena(String YYY){
        this.driver.findElement(InicioSesionPage.IngresarPass).sendKeys(YYY);
    }

    public void Ingreso(){
        this.driver.findElement(InicioSesionPage.botonfinallogin).click();
    }

    public void ValidarqueInicioSesion(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.titleContains("Store"));
        String tituloweb = driver.getTitle();
        Assertions.assertTrue(tituloweb.contains("Store"));
        System.out.println("Login Exitoso");
    }

}
