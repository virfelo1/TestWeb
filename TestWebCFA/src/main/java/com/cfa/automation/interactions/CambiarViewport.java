package com.cfa.automation.interactions;

import com.cfa.automation.utils.Constantes;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.Dimension;

public class CambiarViewport implements Interaction {

    private final int ancho;
    private final int alto;

    public CambiarViewport(int ancho, int alto) {
        this.ancho = ancho;
        this.alto = alto;
    }

    public static CambiarViewport aMovil() {
        return new CambiarViewport(Constantes.MOBILE_WIDTH, Constantes.MOBILE_HEIGHT);
    }

    public static CambiarViewport aEscritorio() {
        return new CambiarViewport(1920, 1080);
    }

    public static CambiarViewport aDimension(int ancho, int alto) {
        return new CambiarViewport(ancho, alto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        BrowseTheWeb.as(actor).getDriver()
                .manage()
                .window()
                .setSize(new Dimension(ancho, alto));
    }
}
