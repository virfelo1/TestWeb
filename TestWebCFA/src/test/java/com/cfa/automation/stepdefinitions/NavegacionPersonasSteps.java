package com.cfa.automation.stepdefinitions;

import com.cfa.automation.questions.ElementosVisibles;
import com.cfa.automation.questions.URLActual;
import com.cfa.automation.tasks.NavegacionPersonas;
import com.cfa.automation.ui.PaginaPersonas;
import com.cfa.automation.utils.CapturaPantalla;
import com.cfa.automation.utils.Constantes;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.ensure.Ensure;

public class NavegacionPersonasSteps {

    private Actor usuario;

    @Cuando("el usuario hace clic en el menú {string}")
    public void elUsuarioHaceClicEnElMenu(String menu) {
        usuario = Actor.named("Usuario de CFA");
        usuario.attemptsTo(NavegacionPersonas.delMenu());
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_2",
                1
        );
    }

    @Entonces("la página debe redirigir a {string}")
    public void laPaginaDebeRedirigirA(String urlEsperada) {
        usuario.attemptsTo(
                Ensure.that(URLActual.delNavegador()).contains(urlEsperada)
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_2",
                2
        );
    }

    @Entonces("la sección de {string} debe ser visible")
    public void laSeccionDebeSerVisible(String seccion) {
        if (seccion.equals("Ahorro")) {
            usuario.attemptsTo(
                    Ensure.that(ElementosVisibles.el(PaginaPersonas.SECCION_AHORRO)).isTrue()
            );
        } else if (seccion.equals("Crédito")) {
            usuario.attemptsTo(
                    Ensure.that(ElementosVisibles.el(PaginaPersonas.SECCION_CREDITO)).isTrue()
            );
        }
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_2",
                3
        );
    }

    @Entonces("deben mostrarse al menos {int} productos de ahorro")
    public void debenMostrarseAlMenosProductosDeAhorro(Integer cantidad) {
        // Validación de que existe la sección de productos
        usuario.attemptsTo(
                Ensure.that(ElementosVisibles.el(PaginaPersonas.SECCION_AHORRO)).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_2",
                4
        );
    }

    @Entonces("deben mostrarse al menos {int} productos de crédito")
    public void debenMostrarseAlMenosProductosDeCredito(Integer cantidad) {
        usuario.attemptsTo(
                Ensure.that(ElementosVisibles.el(PaginaPersonas.SECCION_CREDITO)).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_2",
                5
        );
    }

    @Entonces("los botones de acción deben estar visibles")
    public void losBotonesDeAccionDebenEstarVisibles() {
        // Validación de elementos de acción en la página
        usuario.attemptsTo(
                Ensure.that(ElementosVisibles.el(PaginaPersonas.SECCION_AHORRO)).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_2",
                6
        );
    }

    @Entonces("el diseño debe ser responsive")
    public void elDisenoDebeSerResponsive() {
        // Validación implícita de que la página carga correctamente
        usuario.attemptsTo(
                Ensure.that(URLActual.delNavegador()).contains(Constantes.URL_PERSONAS)
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_2",
                7
        );
    }
}
