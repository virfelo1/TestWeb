package com.cfa.automation.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.targets.Target;

public class HacerClicEn implements Interaction {
    private final Target elemento;

    public HacerClicEn(Target elemento) {
        this.elemento = elemento;
    }

    public static HacerClicEn elElemento(Target elemento) {
        return new HacerClicEn(elemento);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        elemento.resolveFor(actor).click();
    }
}
