package com.cfa.automation.tasks;

import com.cfa.automation.ui.MenuNavegacion;
import com.cfa.automation.ui.PaginaInicio;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class ConsultarCanalesContacto implements Task {

    public static ConsultarCanalesContacto lineasAtencion() {
        return Tasks.instrumented(ConsultarCanalesContacto.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                net.serenitybdd.screenplay.actions.Click.on(PaginaInicio.MENU_CANALES), // Clic normal primero

                // Si el menú no redirige, forzamos el clic en el submenú vía JS
                net.serenitybdd.screenplay.Task.where("{0} fuerza el clic en submenú Canales", a -> {
                    try {
                        WebElement subMenu = MenuNavegacion.SUBMENU_LINEAS.resolveFor(a).getElement();
                        JavascriptExecutor js = (JavascriptExecutor) BrowseTheWeb.as(a).getDriver();
                        js.executeScript("arguments[0].click();", subMenu);
                    } catch (Exception e) {
                        System.err.println("Error forzando clic en canales: " + e.getMessage());
                    }
                })
        );
    }
}