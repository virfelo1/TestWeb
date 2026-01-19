package com.cfa.automation.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.cfa.automation.stepdefinitions",
        tags = "@CasoPrueba1 or @CasoPrueba2 or @CasoPrueba3 or @CasoPrueba4 or @CasoPrueba5",
        plugin = {"pretty"}
)
public class RunnerTest {

    private static final Logger LOGGER = LoggerFactory.getLogger(RunnerTest.class);

    /**
     * Punto de entrada cuando se ejecuta directamente esta clase (no el JAR).
     * Permite lanzar los tests vía:
     *   java -cp ... org.junit.runner.JUnitCore com.cfa.automation.runners.RunnerTest
     * o simplemente ejecutando el main desde el IDE.
     */
    public static void main(String[] args) {
        LOGGER.info("==== Inicio de ejecución de RunnerTest (JUnitCore) ====");

        if (args != null && args.length > 0) {
            LOGGER.info("Argumentos recibidos: {}", (Object) args);
        }

        long inicio = System.currentTimeMillis();

        Result result = JUnitCore.runClasses(RunnerTest.class);

        long duracion = System.currentTimeMillis() - inicio;

        if (!result.getFailures().isEmpty()) {
            LOGGER.error("Se encontraron {} tests fallidos:", result.getFailures().size());
            for (Failure failure : result.getFailures()) {
                LOGGER.error(" - Test fallido: {}", failure.toString());
            }
        }

        LOGGER.info("Tests ejecutados: {}", result.getRunCount());
        LOGGER.info("Fallidos: {}", result.getFailureCount());
        LOGGER.info("Ignorados: {}", result.getIgnoreCount());
        LOGGER.info("Duración total: {} ms", duracion);
        LOGGER.info("Resultado global: {}", result.wasSuccessful() ? "OK" : "FALLÓ");
        LOGGER.info("==== Fin de ejecución de RunnerTest (JUnitCore) ====");

        // Código de salida acorde al resultado
        if (!result.wasSuccessful()) {
            System.exit(1);
        }
    }
}