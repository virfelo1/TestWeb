package com.cfa.automation.abilities;

import net.serenitybdd.screenplay.Ability;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.RefersToActor;
import org.openqa.selenium.WebDriver;

public class UsarNavegador implements Ability, RefersToActor {

    private final WebDriver driver;
    private Actor actor;

    public UsarNavegador(WebDriver driver) {
        this.driver = driver;
    }

    public static UsarNavegador con(WebDriver driver) {
        return new UsarNavegador(driver);
    }

    public static WebDriver comoActor(Actor actor) {
        return actor.abilityTo(UsarNavegador.class).driver;
    }

    public WebDriver getDriver() {
        return driver;
    }

    @Override
    public <T extends Ability> T asActor(Actor actor) {
        this.actor = actor;
        return (T) this;
    }
}
