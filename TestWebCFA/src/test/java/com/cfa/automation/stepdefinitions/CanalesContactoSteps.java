package com.cfa.automation.stepdefinitions;

import com.cfa.automation.questions.InformacionContacto;
import com.cfa.automation.tasks.ConsultarCanalesContacto;
import com.cfa.automation.utils.CapturaPantalla;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.actors.OnStage; // Importante
import org.openqa.selenium.JavascriptExecutor;

public class CanalesContactoSteps {

    // Método para recuperar al actor correctamente
    private Actor usuario() {
        return OnStage.theActorCalled("Usuario de CFA");
    }

    @Cuando("el usuario accede a {string} y selecciona {string}")
    public void elUsuarioAccedeAYSelecciona(String menu, String submenu) {
        usuario().attemptsTo(
                // 1. Scroll al inicio (Top) para que el header sea clickeable
                Task.where("{0} resetea scroll al inicio", actor -> {
                    ((JavascriptExecutor) BrowseTheWeb.as(actor).getDriver())
                            .executeScript("window.scrollTo({top: 0, behavior: 'instant'});");
                }),
                // 2. Ejecuta la navegación (ahora con el clic forzado)
                ConsultarCanalesContacto.lineasAtencion()
        );

        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario()).getDriver(),
                "acceso_canales_contacto",
                1
        );
    }

    @Entonces("debe mostrarse la línea de Antioquia {string}")
    public void debeMostrarseLinea(String numero) {
        usuario().attemptsTo(
                // 3. Scroll forzado al FOOTER (donde están los números de teléfono)
                Task.where("{0} hace scroll al final de la página", actor -> {
                    try {
                        JavascriptExecutor js = (JavascriptExecutor) BrowseTheWeb.as(actor).getDriver();
                        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
                        Thread.sleep(2000); // Espera para que el DOM se actualice y capture bien
                    } catch (Exception e) {}
                }),
                Ensure.that(InformacionContacto.contieneTexto(numero)).isTrue()
        );

        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario()).getDriver(),
                "verificacion_lineas_footer",
                2
        );
    }

    @Entonces("debe mostrarse la línea única nacional {string}")
    public void debeMostrarseLineaNacional(String numero) {
        usuario().attemptsTo(
                Ensure.that(InformacionContacto.contieneTexto(numero)).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario()).getDriver(),
                "caso_prueba_4",
                3
        );
    }

    @Entonces("debe mostrarse el número de Barranquilla {string}")
    public void debeMotrarseNumeroBarranquilla(String numero) {
        usuario().attemptsTo(
                Ensure.that(InformacionContacto.contieneTexto(numero)).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario()).getDriver(),
                "caso_prueba_4",
                4
        );
    }

    @Entonces("debe mostrarse el número de Bogotá {string}")
    public void debeMostrarseNumeroBogota(String numero) {
        usuario().attemptsTo(
                Ensure.that(InformacionContacto.contieneTexto(numero)).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario()).getDriver(),
                "caso_prueba_4",
                5
        );
    }

    @Entonces("debe mostrarse el número de Cali {string}")
    public void debeMostrarseNumeroCali(String numero) {
        usuario().attemptsTo(
                Ensure.that(InformacionContacto.contieneTexto(numero)).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario()).getDriver(),
                "caso_prueba_4",
                6
        );
    }

    @Entonces("debe mostrarse la dirección {string}")
    public void debeMostrarseLaDireccion(String direccion) {
        usuario().attemptsTo(
                Ensure.that(InformacionContacto.contieneTexto(direccion)).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario()).getDriver(),
                "caso_prueba_4",
                7
        );
    }

    @Entonces("los números telefónicos deben tener formato correcto")
    public void losNumerosTelefnicosDebenTenerFormatoCorrecto() {
        usuario().attemptsTo(
                Ensure.that(InformacionContacto.contieneTexto("604")).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario()).getDriver(),
                "caso_prueba_4",
                8
        );
    }
}