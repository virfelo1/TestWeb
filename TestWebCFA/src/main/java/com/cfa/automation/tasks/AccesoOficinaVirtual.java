package com.cfa.automation.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import com.cfa.automation.ui.PaginaInicio;

public class AccesoOficinaVirtual implements Task {

    // ESTO ES LO QUE FALTA: El método que llama el Step Definition
    public static AccesoOficinaVirtual desdeInicio() {
        return Tasks.instrumented(AccesoOficinaVirtual.class);
    }

    @Override
    public <T extends net.serenitybdd.screenplay.Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaInicio.BOTON_OFICINA_VIRTUAL)
        );
    }
}