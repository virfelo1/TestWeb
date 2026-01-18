package com.cfa.automation.tasks;

import com.cfa.automation.interactions.EsperarCarga;
import com.cfa.automation.ui.PaginaInicio;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class NavegacionPersonas implements Task {

    public static NavegacionPersonas delMenu() {
        return instrumented(NavegacionPersonas.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaInicio.MENU_PERSONAS),
                EsperarCarga.paginaCompleta()
        );
    }
}
