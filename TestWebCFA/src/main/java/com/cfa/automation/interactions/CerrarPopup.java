package com.cfa.automation.interactions;

import com.cfa.automation.ui.PaginaPopup;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CerrarPopup implements Interaction {

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Esperamos hasta 5 segundos a que aparezca, si no aparece, continuamos
        try {
            actor.attemptsTo(
                    WaitUntil.the(PaginaPopup.BOTON_CERRAR_POPUP, isVisible()).forNoMoreThan(10).seconds(),
                    Click.on(PaginaPopup.BOTON_CERRAR_POPUP)
            );
        } catch (Exception e) {
            // Si el popup no aparece o no se puede cerrar, que el test siga
            System.out.println("Popup no detectado o ya cerrado.");
        }
    }

    public static CerrarPopup siAparece() {
        return new CerrarPopup();
    }
}