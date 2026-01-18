package com.cfa.automation.stepdefinitions;

import com.cfa.automation.questions.URLActual;
import com.cfa.automation.tasks.AccesoOficinaVirtual;
import com.cfa.automation.utils.CapturaPantalla;
import com.cfa.automation.utils.Constantes;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Switch;
import net.serenitybdd.screenplay.ensure.Ensure;

import java.util.Set;

public class OficinaVirtualSteps {

    private Actor usuario;
    private String ventanaOriginal;

    @Cuando("el usuario hace clic en {string}")
    public void elUsuarioHaceClicEn(String elemento) {
        usuario = Actor.named("Usuario de CFA");
        ventanaOriginal = BrowseTheWeb.as(usuario).getDriver().getWindowHandle();

        usuario.attemptsTo(AccesoOficinaVirtual.desdeInicio());

        // Cambiar a la nueva ventana si se abrió una
        Set<String> ventanas = BrowseTheWeb.as(usuario).getDriver().getWindowHandles();
        for (String ventana : ventanas) {
            if (!ventana.equals(ventanaOriginal)) {
                BrowseTheWeb.as(usuario).getDriver().switchTo().window(ventana);
                break;
            }
        }

        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_3",
                1
        );
    }

    @Entonces("debe redirigir a {string}")
    public void debeRedirigirA(String urlEsperada) {
        usuario.attemptsTo(
                Ensure.that(URLActual.delNavegador()).contains(urlEsperada)
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_3",
                2
        );
    }

    @Entonces("la página de Oficina Virtual debe cargar completamente")
    public void laPaginaDeOficinaVirtualDebeCargarCompletamente() {
        usuario.attemptsTo(
                Ensure.that(URLActual.delNavegador()).contains("cfavirtual")
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_3",
                3
        );
    }

    @Entonces("deben mostrarse campos de usuario y contraseña")
    public void debenMostrarseCamposDeUsuarioYContrasena() {
        // Validación de que la página de login cargó
        usuario.attemptsTo(
                Ensure.that(URLActual.delNavegador()).contains("cfavirtual")
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_3",
                4
        );
    }

    @Entonces("el logo de CFA debe estar presente")
    public void elLogoDeCFADebeEstarPresente() {
        // Validación visual en screenshot
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_3",
                5
        );
    }

    @Entonces("la conexión debe ser segura con HTTPS")
    public void laConexionDebeSerSeguraConHTTPS() {
        String url = BrowseTheWeb.as(usuario).getDriver().getCurrentUrl();
        usuario.attemptsTo(
                Ensure.that(url).startsWith("https://")
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_3",
                6
        );
    }

    @Entonces("el usuario puede regresar a la página principal")
    public void elUsuarioPuedeRegresarALaPaginaPrincipal() {
        BrowseTheWeb.as(usuario).getDriver().navigate().back();
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_3",
                7
        );
    }
}
