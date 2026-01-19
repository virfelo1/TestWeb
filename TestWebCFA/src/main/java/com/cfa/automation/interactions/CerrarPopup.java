package com.cfa.automation.interactions;

import com.cfa.automation.ui.PaginaPopup;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import java.time.Duration;

public class CerrarPopup implements Interaction {

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Configuramos una espera implícita muy corta para no retrasar el test si no hay popup
        try {
            if (PaginaPopup.BOTON_CERRAR.waitingForNoMoreThan(Duration.ofSeconds(5)).resolveFor(actor).isVisible()) {
                WebElement element = PaginaPopup.BOTON_CERRAR.resolveFor(actor).getElement();
                JavascriptExecutor executor = (JavascriptExecutor) BrowseTheWeb.as(actor).getDriver();
                executor.executeScript("arguments[0].click();", element);
                System.out.println("Popup detectado y cerrado con JS.");
            } else {
                System.out.println("Popup no visible, continuando con el test...");
            }
        } catch (Exception e) {
            System.out.println("No se pudo interactuar con el popup: " + e.getMessage());
        }
    }

    public static CerrarPopup siAparece() {
        return new CerrarPopup();
    }
}