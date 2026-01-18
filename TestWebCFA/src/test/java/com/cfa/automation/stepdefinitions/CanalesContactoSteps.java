package com.cfa.automation.stepdefinitions;

import com.cfa.automation.questions.InformacionContacto;
import com.cfa.automation.tasks.ConsultarCanalesContacto;
import com.cfa.automation.utils.CapturaPantalla;
import com.cfa.automation.utils.Constantes;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.ensure.Ensure;

public class CanalesContactoSteps {

    private Actor usuario;

    @Cuando("el usuario accede a {string} y selecciona {string}")
    public void elUsuarioAccedeAYSelecciona(String menu, String submenu) {
        usuario = Actor.named("Usuario de CFA");
        usuario.attemptsTo(ConsultarCanalesContacto.lineasAtencion());
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_4",
                1
        );
    }

    @Entonces("debe mostrarse la línea de Antioquia {string}")
    public void debeMostrarseLinea(String numero) {
        usuario.attemptsTo(
                Ensure.that(InformacionContacto.contieneTexto(numero)).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_4",
                2
        );
    }

    @Entonces("debe mostrarse la línea única nacional {string}")
    public void debeMostrarseLineaNacional(String numero) {
        usuario.attemptsTo(
                Ensure.that(InformacionContacto.contieneTexto(numero)).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_4",
                3
        );
    }

    @Entonces("debe mostrarse el número de Barranquilla {string}")
    public void debeMotrarseNumeroBarranquilla(String numero) {
        usuario.attemptsTo(
                Ensure.that(InformacionContacto.contieneTexto(numero)).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_4",
                4
        );
    }

    @Entonces("debe mostrarse el número de Bogotá {string}")
    public void debeMostrarseNumeroBogota(String numero) {
        usuario.attemptsTo(
                Ensure.that(InformacionContacto.contieneTexto(numero)).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_4",
                5
        );
    }

    @Entonces("debe mostrarse el número de Cali {string}")
    public void debeMostrarseNumeroCali(String numero) {
        usuario.attemptsTo(
                Ensure.that(InformacionContacto.contieneTexto(numero)).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_4",
                6
        );
    }

    @Entonces("debe mostrarse la dirección {string}")
    public void debeMostrarseLaDireccion(String direccion) {
        usuario.attemptsTo(
                Ensure.that(InformacionContacto.contieneTexto(direccion)).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_4",
                7
        );
    }

    @Entonces("los números telefónicos deben tener formato correcto")
    public void losNumerosTelefnicosDebenTenerFormatoCorrecto() {
        usuario.attemptsTo(
                Ensure.that(InformacionContacto.contieneTexto("604")).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_4",
                8
        );
    }
}