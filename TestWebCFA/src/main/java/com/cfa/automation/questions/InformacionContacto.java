package com.cfa.automation.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.By;

public class InformacionContacto implements Question<Boolean> {

    private final String textoEsperado;

    public InformacionContacto(String textoEsperado) {
        this.textoEsperado = textoEsperado;
    }

    public static InformacionContacto contieneTexto(String texto) {
        return new InformacionContacto(texto);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        String paginaTexto = BrowseTheWeb.as(actor).getDriver()
                .findElement(By.tagName("body"))
                .getText();
        return paginaTexto.contains(textoEsperado);
    }
}
