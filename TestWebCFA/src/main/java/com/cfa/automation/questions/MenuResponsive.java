package com.cfa.automation.questions;

import com.cfa.automation.ui.MenuNavegacion;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;

public class MenuResponsive implements Question<Boolean> {

    public static MenuResponsive estaVisible() {
        return new MenuResponsive();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        // Usamos el Target que ya definiste en tu clase UI
        return Visibility.of(MenuNavegacion.MENU_HAMBURGUESA).answeredBy(actor);
    }
}