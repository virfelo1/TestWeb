package com.cfa.automation.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EsperarCarga implements Interaction {

    private final int segundos;

    public EsperarCarga(int segundos) {
        this.segundos = segundos;
    }

    public static EsperarCarga durante(int segundos) {
        return new EsperarCarga(segundos);
    }

    public static EsperarCarga paginaCompleta() {
        return new EsperarCarga(10);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriverWait wait = new WebDriverWait(
                BrowseTheWeb.as(actor).getDriver(),
                Duration.ofSeconds(segundos)
        );
        wait.until(ExpectedConditions.jsReturnsValue(
                "return document.readyState === 'complete';"
        ));
    }
}