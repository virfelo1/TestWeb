package com.cfa.automation;

import net.serenitybdd.cucumber.cli.Main;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LauncherMain {

    public static void main(String[] args) throws Throwable {
        // 1. Configuraciones básicas de Serenity para ejecución directa
        if (System.getProperty("webdriver.driver") == null) {
            System.setProperty("webdriver.driver", "chrome");
        }
        System.setProperty("serenity.console.colors", "true");

        String tags = System.getProperty("cucumber.filter.tags", "").trim();

        List<String> options = new ArrayList<>(Arrays.asList(
                "--glue", "com.cfa.automation.stepdefinitions",
                "--plugin", "pretty",
                // Plugin de Serenity (Obligatorio para que abra el navegador)
                "--plugin", "io.cucumber.core.plugin.SerenityReporterParallel",
                "--plugin", "json:target/cucumber-reports/cucumber.json"
        ));

        if (!tags.isEmpty()) {
            options.add("--tags");
            options.add(tags);
        }

        /**
         * IMPORTANTE: Usamos 'classpath:features' en lugar de rutas de disco duro.
         * Esto funciona tanto en el IDE como dentro del JAR empaquetado.
         */
        options.add("classpath:features");

        if (args != null && args.length > 0) {
            options.addAll(Arrays.asList(args));
        }

        // Ejecutar el motor de Cucumber
        Main.main(options.toArray(new String[0]));
    }
}