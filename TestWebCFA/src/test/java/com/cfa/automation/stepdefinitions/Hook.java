package com.cfa.automation.stepdefinitions;

import io.cucumber.java.Before;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

public class Hook {
    @Before
    public void prepararEscenario() {
        // Esto le da la habilidad de navegar a CUALQUIER actor en CUALQUIER clase de steps
        OnStage.setTheStage(new OnlineCast());
    }
}