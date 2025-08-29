package com.nttdata.stepsdefinitions;

import com.nttdata.page.PaginaPrincipalPage;
import com.nttdata.page.ProductoPage;
import com.nttdata.steps.*;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

import static com.nttdata.core.DriverManager.getDriver;
import static com.nttdata.core.DriverManager.screenShot;

public class PrecioProductoStepsDef {
    private WebDriver driver;

    @Given("estoy en la página de la tienda")
    public void estoyEnLaPáginaDeLaTienda() {
        driver = getDriver();
        driver.get("https://qalab.bensg.com/store/");
        screenShot();
    }

    @And("me logueo con mi usuario {string} y clave {string}")
    public void meLogueoConMiUsuarioYClave(String XXX, String YYY) {
        InicioSesionSteps inicioSesionSteps = new InicioSesionSteps(driver);
        inicioSesionSteps.IngresoPaginaInicio();
        inicioSesionSteps.IngresarUsuario(XXX);
        inicioSesionSteps.IngresarContrasena(YYY);
        screenShot();
        inicioSesionSteps.Ingreso();
        screenShot();
        inicioSesionSteps.ValidarqueInicioSesion();
        screenShot();

    }

    @When("navego a la {string} y subcategoría {string}")
    public void navegoALaYSubcategoría(String categoria, String Men) {
        PaginaPrincipalSteps paginaPrincipalSteps = new PaginaPrincipalSteps(driver);
        paginaPrincipalSteps.ColocarseEncimadelInputCategorias(categoria, Men);
        screenShot();
        this.driver.findElement(PaginaPrincipalPage.Men).click();
        screenShot();
    }

    @And("agrego {int} unidades del primer producto al carrito")
    public void agregoUnidadesDelPrimerProductoAlCarrito(int Cantidad) {
        MenSteps menSteps = new MenSteps(driver);
        menSteps.IngresarAlProducto();
        ProductoPage.productoSeleccionado = driver.findElement(ProductoPage.ProductoSeleccionado).getText();
        menSteps.IngresarCantidadRequerida(Cantidad);
        screenShot();
        menSteps.PulsarBotonAnadirCarrtio();
        screenShot();
        ProductoPage.cantidadAgregada = Cantidad;
    }

    @Then("valido en el popup la confirmación del producto agregado")
    public void validoEnElPopupLaConfirmaciónDelProductoAgregado() {
        PrecioProductoSteps precioProductoSteps = new PrecioProductoSteps(driver);
        precioProductoSteps.UbicarPopup();
        precioProductoSteps.UbicarMensajedeConfirmacion();
        precioProductoSteps.ValidarProducto();
        precioProductoSteps.ValidarCantidad();
    }

    @And("valido en el popup que el monto total sea calculado correctamente")
    public void validoEnElPopupQueElMontoTotalSeaCalculadoCorrectamente() {
        PrecioProductoSteps precioProductoSteps = new PrecioProductoSteps(driver);
        precioProductoSteps.PrecioEsperado();
        precioProductoSteps.PrecioenPopup();
        precioProductoSteps.ValidarCalculoCorrecto();

    }

    @When("finalizo la compra")
    public void finalizoLaCompra() {
        driver.findElement(ProductoPage.BotonFinalizarCompra).click();
        screenShot();
    }

    @Then("valido el título de la página del carrito")
    public void validoElTítuloDeLaPáginaDelCarrito() {
        CarritoSteps carritoSteps = new CarritoSteps(driver);
        carritoSteps.Extraertitulo();
        carritoSteps.ValidarTitulodePaginaCarrito();
        screenShot();
    }

    @And("vuelvo a validar el cálculo de precios en el carrito")
    public void vuelvoAValidarElCálculoDePreciosEnElCarrito() {
        CarritoSteps carritoSteps = new CarritoSteps(driver);
        carritoSteps.CalculoenPaginaCarrito();
        carritoSteps.PrecioenPaginaCarrito();
        System.out.println("TEST COMPLETADO");
    }
}
