package com.cfa.automation.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.cfa.automation.stepdefinitions",
        tags = "@CasoPrueba1 or @CasoPrueba2 or @CasoPrueba3 or @CasoPrueba4 or @CasoPrueba5",
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",
                "json:target/cucumber-reports/cucumber.json"
        }
)
public class RunnerTest {
    // Este runner ejecuta todos los casos de prueba con Serenity BDD
}
