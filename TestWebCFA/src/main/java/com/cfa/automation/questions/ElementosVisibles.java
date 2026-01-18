package com.cfa.automation.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;
import net.serenitybdd.screenplay.targets.Target;

public class ElementosVisibles implements Question<Boolean> {

    private final Target elemento;

    public ElementosVisibles(Target elemento) {
        this.elemento = elemento;
    }

    public static ElementosVisibles el(Target elemento) {
        return new ElementosVisibles(elemento);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return Visibility.of(elemento).answeredBy(actor);
    }
}
