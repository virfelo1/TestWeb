package com.cfa.automation.questions;

import com.cfa.automation.ui.MenuNavegacion;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

public class MenuResponsive implements Question<Boolean> {

    public static MenuResponsive estaVisible() {
        return new MenuResponsive();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        // Buscar elementos típicos de menú hamburguesa
        String[] selectores = {
                "button.menu-toggle",
                ".navbar-toggle",
                ".mobile-menu-toggle",
                "[class*='hamburger']",
                "[class*='menu-icon']",
                "button[aria-label*='menu']",
                "i.fa-bars"
        };

        for (String selector : selectores) {
            try {
                return driver.findElement(By.cssSelector(selector)).isDisplayed();
            } catch (NoSuchElementException e) {
                // Continuar con el siguiente selector
            }
        }

        return false;
    }
}