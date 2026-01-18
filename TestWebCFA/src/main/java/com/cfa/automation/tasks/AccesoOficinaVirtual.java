package com.cfa.automation.tasks;

import com.cfa.automation.interactions.EsperarCarga;
import com.cfa.automation.ui.PaginaInicio;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class AccesoOficinaVirtual implements Task {

    public static AccesoOficinaVirtual desdeInicio() {
        return instrumented(AccesoOficinaVirtual.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaInicio.BOTON_OFICINA_VIRTUAL),
                EsperarCarga.durante(5)
        );
    }
}