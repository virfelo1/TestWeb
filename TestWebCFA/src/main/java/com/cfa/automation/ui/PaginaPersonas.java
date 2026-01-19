package com.cfa.automation.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaPersonas {

    public static final Target SECCION_AHORRO = Target.the("Sección de Ahorro")
            .located(By.xpath("//h2[contains(.,'Ahorro')] | //h3[contains(.,'Ahorro')]"));

    public static final Target SECCION_CREDITO = Target.the("Sección de Crédito")
            .locatedBy("//h2[contains(.,'Crédito')] | //section[contains(@id,'credito')] | //div[contains(@class,'elementor-widget-container')]//h2[contains(text(),'Crédito')]");

    public static final Target PRODUCTOS_AHORRO = Target.the("Productos de Ahorro")
            .located(By.xpath("//div[contains(@class,'producto') or contains(@class,'card')]//h3 | //div[contains(@class,'producto') or contains(@class,'card')]//h4"));

    public static final Target PRODUCTOS_CREDITO = Target.the("Productos de Crédito")
            .located(By.xpath("//div[contains(@class,'credito')]//h3 | //div[contains(@class,'credito')]//h4"));

    public static final Target BOTON_AHORRA_CON_CFA = Target.the("Botón Ahorra con CFA")
            .located(By.linkText("Ahorra con cfa"));

    public static final Target BOTON_SOLICITAR_CREDITO = Target.the("Botón Solicitar Crédito")
            .located(By.linkText("Solicitar crédito ahora"));

    public static final Target TITULO_PAGINA = Target.the("Título de la página Personas")
            .located(By.tagName("h1"));

    public static final Target DESCRIPCION_PRODUCTOS = Target.the("Descripción de productos")
            .located(By.xpath("//p[contains(@class,'description') or contains(@class,'texto')]"));
}
