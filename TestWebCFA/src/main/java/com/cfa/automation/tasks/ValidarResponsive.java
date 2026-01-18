package com.cfa.automation.tasks;

import com.cfa.automation.interactions.CambiarViewport;
import com.cfa.automation.interactions.EsperarCarga;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ValidarResponsive implements Task {

    public static ValidarResponsive enMovil() {
        return instrumented(ValidarResponsive.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                CambiarViewport.aMovil(),
                EsperarCarga.durante(3)
        );
    }
}