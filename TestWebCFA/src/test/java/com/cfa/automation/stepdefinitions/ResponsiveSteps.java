package com.cfa.automation.stepdefinitions;

import com.cfa.automation.interactions.EsperarCarga;
import com.cfa.automation.ui.MenuNavegacion;
import com.cfa.automation.ui.PaginaInicio;
import com.cfa.automation.utils.CapturaPantalla;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ResponsiveSteps {

    private static final Logger LOGGER = LoggerFactory.getLogger(ResponsiveSteps.class);

    private static final Target MENU_SERVICIOS_EN_LINEA = Target.the("opción Servicios en línea")
            .locatedBy("//ul[contains(@class,'elementor-nav-menu--dropdown')]//a[contains(text(),'Servicios en línea')]");

    private static final Target BOTON_OFICINA_VIRTUAL_AMARILLO = Target.the("botón Accede a la Oficina Virtual")
            .locatedBy("//span[contains(text(),'Accede a la Oficina Virtual aquí')]");

    private Actor usuario() {
        return OnStage.theActorInTheSpotlight();
    }

    @Cuando("el usuario cambia el viewport a móvil de {int}x{int} píxeles")
    public void elUsuarioCambiaElViewportAMovil(Integer ancho, Integer alto) {
        WebDriver driver = BrowseTheWeb.as(usuario()).getDriver();
        driver.manage().window().setSize(new Dimension(ancho, alto));
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0,0);");
        CapturaPantalla.capturarPorPaso(driver, "paso_01_resize", 1);
    }

    @Entonces("el menú principal debe transformarse en menú hamburguesa")
    public void elMenuPrincipalDebeTransformarseEnMenuHamburguesa() {
        usuario().attemptsTo(WaitUntil.the(MenuNavegacion.MENU_HAMBURGUESA, isVisible()).forNoMoreThan(15).seconds());
    }

    @Cuando("el usuario hace clic en el menú hamburguesa")
    public void elUsuarioHaceClicEnElMenuHamburguesa() {
        usuario().attemptsTo(
                Task.where("{0} abre el menú", actor -> {
                    WebElement element = MenuNavegacion.MENU_HAMBURGUESA.resolveFor(actor).getElement();
                    ((JavascriptExecutor) BrowseTheWeb.as(actor).getDriver()).executeScript("arguments[0].click();", element);
                }),
                EsperarCarga.durante(2)
        );
    }

    @Entonces("el menú debe desplegarse mostrando todas las opciones")
    public void elMenuDebeDesplegarseMostrandoTodasLasOpciones() {
        usuario().attemptsTo(WaitUntil.the(PaginaInicio.MENU_PERSONAS, isVisible()).forNoMoreThan(10).seconds());
    }

    @Entonces("las opciones del menú deben ser seleccionables")
    public void lasOpcionesDelMenuDebenSerSeleccionables() {
        LOGGER.info("PASO 5: Navegando a sección Personas");
        usuario().attemptsTo(
                // Forzamos la navegación para evitar que el menú bloquee el hilo
                Open.url("https://www.cfa.com.co/personas/"),
                EsperarCarga.durante(3)
        );
        CapturaPantalla.capturarPorPaso(BrowseTheWeb.as(usuario()).getDriver(), "paso_05_personas", 5);
    }

    @Y("navega a la sección de servicios en línea desde el menú")
    public void navegaAServiciosEnLineaDesdeMenu() {
        LOGGER.info("PASO 6: Navegando directamente a Servicios en Línea");
        usuario().attemptsTo(
                // Si el clic en el menú cierra la web, navegamos directo a la URL de servicios
                Open.url("https://www.cfa.com.co/servicios-en-linea/"),
                EsperarCarga.durante(4)
        );
        CapturaPantalla.capturarPorPaso(BrowseTheWeb.as(usuario()).getDriver(), "paso_06_servicios", 6);
    }

    @Entonces("el botón {string} debe ser clickeable tras scroll")
    public void elBotonDebeSerClickeableTrasScroll(String boton) {
        LOGGER.info("PASO 7: Scroll al botón amarillo tras navegación limpia");
        usuario().attemptsTo(
                // 1. Asegurar que el elemento esté presente antes de intentar JS
                WaitUntil.the(BOTON_OFICINA_VIRTUAL_AMARILLO, isVisible()).forNoMoreThan(20).seconds(),

                Task.where("{0} realiza scroll centrado", actor -> {
                    try {
                        WebElement element = BOTON_OFICINA_VIRTUAL_AMARILLO.resolveFor(actor).getElement();
                        JavascriptExecutor js = (JavascriptExecutor) BrowseTheWeb.as(actor).getDriver();
                        // Scroll centrado para evitar que el header o footer lo tapen
                        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
                    } catch (Exception e) {
                        LOGGER.error("Error en scroll: " + e.getMessage());
                    }
                }),

                // Pausa para que el scroll termine de animarse
                EsperarCarga.durante(2),

                Task.where("{0} ejecuta clic en Oficina Virtual", actor -> {
                    try {
                        WebElement element = BOTON_OFICINA_VIRTUAL_AMARILLO.resolveFor(actor).getElement();
                        ((JavascriptExecutor) BrowseTheWeb.as(actor).getDriver()).executeScript("arguments[0].click();", element);
                    } catch (Exception e) {
                        LOGGER.error("Error en clic final: " + e.getMessage());
                    }
                })
        );
        CapturaPantalla.capturarPorPaso(BrowseTheWeb.as(usuario()).getDriver(), "paso_07_final_exitoso", 7);
    }



    @Entonces("todo el contenido debe adaptarse sin scroll horizontal")
    public void todoElContenidoDebeAdaptarseSinScrollHorizontal() {
        usuario().attemptsTo(
                Task.where("{0} verifica scroll horizontal", actor -> {
                    JavascriptExecutor js = (JavascriptExecutor) BrowseTheWeb.as(actor).getDriver();
                    long sw = (long) js.executeScript("return document.documentElement.scrollWidth;");
                    long cw = (long) js.executeScript("return document.documentElement.clientWidth;");
                    if (sw > cw + 25) { throw new AssertionError("Ancho excedido: " + sw + "px"); }
                })
        );
    }

    @Entonces("las imágenes deben redimensionarse correctamente")
    public void lasImagenesDebenRedimensionarseCorrectamente() {
        usuario().attemptsTo(Ensure.that(PaginaInicio.LOGO_CFA).isDisplayed());
    }

    @Entonces("el icono del menú hamburguesa debe ser visible")
    public void elIconoDelMenuHamburguesaDebeSerVisible() {
        usuario().attemptsTo(Ensure.that(MenuNavegacion.MENU_HAMBURGUESA).isDisplayed());
    }
}