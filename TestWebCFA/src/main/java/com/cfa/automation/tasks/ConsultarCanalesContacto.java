package com.cfa.automation.tasks;

import com.cfa.automation.interactions.EsperarCarga;
import com.cfa.automation.ui.MenuNavegacion;
import com.cfa.automation.ui.PaginaInicio;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.MoveMouse;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ConsultarCanalesContacto implements Task {

    public static ConsultarCanalesContacto lineasAtencion() {
        return instrumented(ConsultarCanalesContacto.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                MoveMouse.to(PaginaInicio.MENU_CANALES_CONTACTO),
                EsperarCarga.durante(2),
                Click.on(MenuNavegacion.SUBMENU_LINEAS_ATENCION),
                EsperarCarga.paginaCompleta()
        );
    }
}