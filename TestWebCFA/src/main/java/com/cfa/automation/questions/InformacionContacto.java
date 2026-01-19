package com.cfa.automation.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.By;

public class InformacionContacto implements Question<Boolean> {
    private String textoEsperado;

    public InformacionContacto(String textoEsperado) {
        this.textoEsperado = textoEsperado;
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        // Obtenemos todo el texto de la página o del contenedor de contactos
        String textoPagina = BrowseTheWeb.as(actor).getDriver().findElement(org.openqa.selenium.By.tagName("body")).getText();

        // Limpiamos espacios dobles y comparamos
        return textoPagina.replace(" ", "").contains(textoEsperado.replace(" ", ""));
    }

    public static InformacionContacto contieneTexto(String texto) {
        return new InformacionContacto(texto);
    }
}
