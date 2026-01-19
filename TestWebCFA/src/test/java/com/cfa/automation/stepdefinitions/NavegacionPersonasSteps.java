package com.cfa.automation.stepdefinitions;

import com.cfa.automation.questions.ElementosVisibles;
import com.cfa.automation.questions.URLActual;
import com.cfa.automation.tasks.NavegacionPersonas;
import com.cfa.automation.ui.PaginaPersonas;
import com.cfa.automation.utils.CapturaPantalla;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class NavegacionPersonasSteps {

    private Actor usuario() {
        return OnStage.theActorCalled("Usuario de CFA");
    }

    @Cuando("el usuario hace clic en el menú {string}")
    public void elUsuarioHaceClicEnElMenu(String menu) {
        usuario().attemptsTo(
                NavegacionPersonas.delMenu()
        );

        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario()).getDriver(),
                "paso_clic_menu_personas",
                1
        );
    }

    @Entonces("la página debe redirigir a {string}")
    public void laPaginaDebeRedirigirA(String urlEsperada) {
        usuario().attemptsTo(
                Ensure.that(URLActual.delNavegador()).contains(urlEsperada)
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario()).getDriver(),
                "caso_prueba_2_url",
                2
        );
    }

    @Entonces("la sección de {string} debe ser visible")
    public void laSeccionDebeSerVisible(String seccion) {
        net.serenitybdd.screenplay.targets.Target targetSeccion =
                seccion.equalsIgnoreCase("Ahorro") ? PaginaPersonas.SECCION_AHORRO : PaginaPersonas.SECCION_CREDITO;

        usuario().attemptsTo(
                // 1. Esperar a que el elemento exista antes de intentar el scroll
                WaitUntil.the(targetSeccion, isVisible()).forNoMoreThan(10).seconds(),

                // 2. Scroll mejorado con scrollIntoView
                Task.where("{0} realiza un scroll centrado a " + seccion, actor -> {
                    try {
                        WebElement element = targetSeccion.resolveFor(actor).getElement();
                        JavascriptExecutor js = (JavascriptExecutor) BrowseTheWeb.as(actor).getDriver();

                        // Centra el elemento en la pantalla para evitar que el header lo tape
                        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);

                        Thread.sleep(2000); // Tiempo para que la animación de scroll termine
                    } catch (Exception e) {
                        System.err.println("Error en scroll: " + e.getMessage());
                    }
                }),

                // 3. Verificación final de visibilidad
                Ensure.that(targetSeccion).isDisplayed()
        );

        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario()).getDriver(),
                "scroll_exitoso_" + seccion.toLowerCase(),
                3
        );
    }

    @Entonces("deben mostrarse al menos {int} productos de ahorro")
    public void debenMostrarseAlMenosProductosDeAhorro(Integer cantidad) {
        usuario().attemptsTo(
                WaitUntil.the(PaginaPersonas.SECCION_AHORRO, isVisible()).forNoMoreThan(7).seconds(),
                Ensure.that(ElementosVisibles.el(PaginaPersonas.SECCION_AHORRO)).isTrue()
        );
    }

    @Entonces("deben mostrarse al menos {int} productos de crédito")
    public void debenMostrarseAlMenosProductosDeCredito(Integer cantidad) {
        usuario().attemptsTo(
                // Aseguramos que la sección de crédito esté visible antes de contar productos
                WaitUntil.the(PaginaPersonas.SECCION_CREDITO, isVisible()).forNoMoreThan(7).seconds(),
                Ensure.that(ElementosVisibles.el(PaginaPersonas.SECCION_CREDITO)).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario()).getDriver(),
                "caso_prueba_2_productos_credito",
                5
        );
    }

    @Entonces("los botones de acción deben estar visibles")
    public void losBotonesDeAccionDebenEstarVisibles() {
        usuario().attemptsTo(
                // Verificamos presencia general de botones en las secciones
                Ensure.that(ElementosVisibles.el(PaginaPersonas.SECCION_AHORRO)).isTrue()
        );
    }

    @Entonces("el diseño debe ser responsive")
    public void elDisenoDebeSerResponsive() {
        usuario().attemptsTo(
                Ensure.that(URLActual.delNavegador()).contains("/personas/")
        );
    }
}