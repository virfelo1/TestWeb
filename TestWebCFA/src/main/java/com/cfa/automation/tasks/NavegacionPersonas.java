package com.cfa.automation.tasks;

import com.cfa.automation.interactions.CerrarPopup;
import com.cfa.automation.ui.PaginaInicio;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import org.openqa.selenium.JavascriptExecutor;

public class NavegacionPersonas implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                // 1. Asegurar que el popup no bloquee
                CerrarPopup.siAparece()
        );

        // 2. Pequeña espera manual para estabilizar la UI
        try { Thread.sleep(1500); } catch (InterruptedException e) { e.printStackTrace(); }

        // 3. Forzar la navegación al atributo href del menú
        // Esto soluciona que solo se despliegue y no entre.
        String urlPersonas = PaginaInicio.MENU_PERSONAS.resolveFor(actor).getAttribute("href");

        if (urlPersonas != null) {
            BrowseTheWeb.as(actor).getDriver().get(urlPersonas);
        } else {
            // Si no tiene href directo, forzamos clic por JS
            JavascriptExecutor executor = (JavascriptExecutor) BrowseTheWeb.as(actor).getDriver();
            executor.executeScript("arguments[0].click();", PaginaInicio.MENU_PERSONAS.resolveFor(actor).getElement());
        }
    }

    public static NavegacionPersonas delMenu() {
        return Tasks.instrumented(NavegacionPersonas.class);
    }
}