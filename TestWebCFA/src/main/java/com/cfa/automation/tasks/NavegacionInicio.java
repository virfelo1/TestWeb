package com.cfa.automation.tasks;

import com.cfa.automation.interactions.AbrirPagina;
import com.cfa.automation.interactions.CerrarPopup;
import com.cfa.automation.interactions.EsperarCarga;
import com.cfa.automation.utils.Constantes;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class NavegacionInicio implements Task {

    public static NavegacionInicio delSitio() {
        return instrumented(NavegacionInicio.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                AbrirPagina.enLaUrl(Constantes.URL_BASE),
                EsperarCarga.paginaCompleta()
        );
    }
}