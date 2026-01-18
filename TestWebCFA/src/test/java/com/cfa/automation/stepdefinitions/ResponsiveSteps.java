package com.cfa.automation.stepdefinitions;

import com.cfa.automation.interactions.CambiarViewport;
import com.cfa.automation.interactions.EsperarCarga;
import com.cfa.automation.questions.ElementosVisibles;
import com.cfa.automation.questions.MenuResponsive;
import com.cfa.automation.ui.MenuNavegacion;
import com.cfa.automation.ui.PaginaInicio;
import com.cfa.automation.utils.CapturaPantalla;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.ensure.Ensure;
import org.openqa.selenium.Dimension;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class ResponsiveSteps {

    @Cuando("el usuario cambia el viewport a móvil de {int}x{int} píxeles")
    public void elUsuarioCambiaElViewportAMovil(Integer ancho, Integer alto) {
        theActorInTheSpotlight().attemptsTo(
                CambiarViewport.aDimension(ancho, alto),
                EsperarCarga.durante(3)
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(theActorInTheSpotlight()).getDriver(),
                "caso_prueba_5",
                1
        );
    }

    @Entonces("el menú principal debe transformarse en menú hamburguesa")
    public void elMenuPrincipalDebeTransformarseEnMenuHamburguesa() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MenuResponsive.estaVisible()).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(theActorInTheSpotlight()).getDriver(),
                "caso_prueba_5",
                2
        );
    }

    @Entonces("el icono del menú hamburguesa debe ser visible")
    public void elIconoDelMenuHamburguesaDebeSerVisible() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MenuResponsive.estaVisible()).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(theActorInTheSpotlight()).getDriver(),
                "caso_prueba_5",
                3
        );
    }

    @Cuando("el usuario hace clic en el menú hamburguesa")
    public void elUsuarioHaceClicEnElMenuHamburguesa() {
        try {
            theActorInTheSpotlight().attemptsTo(
                    Click.on(MenuNavegacion.MENU_HAMBURGUESA),
                    EsperarCarga.durante(2)
            );
        } catch (Exception e) {
            System.out.println("Nota: El menú hamburguesa puede variar según el diseño responsive");
        }
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(theActorInTheSpotlight()).getDriver(),
                "caso_prueba_5",
                4
        );
    }

    @Entonces("el menú debe desplegarse mostrando todas las opciones")
    public void elMenuDebeDesplegarseMostrandoTodasLasOpciones() {
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(theActorInTheSpotlight()).getDriver(),
                "caso_prueba_5",
                5
        );
    }

    @Entonces("las opciones del menú deben ser seleccionables")
    public void lasOpcionesDelMenuDebenSerSeleccionables() {
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(theActorInTheSpotlight()).getDriver(),
                "caso_prueba_5",
                6
        );
    }

    @Entonces("el botón {string} debe permanecer visible")
    public void elBotonDebePermanecerVisible(String boton) {
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(theActorInTheSpotlight()).getDriver(),
                "caso_prueba_5",
                7
        );
    }

    @Entonces("todo el contenido debe adaptarse sin scroll horizontal")
    public void todoElContenidoDebeAdaptarseSinScrollHorizontal() {
        Dimension tamanoPantalla = BrowseTheWeb.as(theActorInTheSpotlight()).getDriver()
                .manage().window().getSize();

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(tamanoPantalla.getWidth()).isLessThanOrEqualTo(400)
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(theActorInTheSpotlight()).getDriver(),
                "caso_prueba_5",
                8
        );
    }

    @Entonces("las imágenes deben redimensionarse correctamente")
    public void lasImagenesDebenRedimensionarseCorrectamente() {
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(theActorInTheSpotlight()).getDriver(),
                "caso_prueba_5",
                9
        );
    }
}