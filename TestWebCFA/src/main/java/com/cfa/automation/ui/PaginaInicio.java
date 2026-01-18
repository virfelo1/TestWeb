package com.cfa.automation.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaInicio {

    public static final Target LOGO_CFA = Target.the("Logo de CFA")
            .located(By.cssSelector("img[alt*='Logo']"));

    public static final Target MENU_INICIO = Target.the("Menú Inicio")
            .located(By.linkText("Inicio"));

    public static final Target MENU_CONOCE_CFA = Target.the("Menú Conoce CFA")
            .located(By.xpath("//a[contains(text(),'Conoce cfa')]"));

    public static final Target MENU_ASOCIADOS = Target.the("Menú Asociados")
            .located(By.linkText("Asociados"));

    public static final Target MENU_PERSONAS = Target.the("Menú Personas")
            .located(By.linkText("Personas"));

    public static final Target MENU_EMPRESAS = Target.the("Menú Empresas")
            .located(By.linkText("Empresas"));

    public static final Target MENU_BENEFICIOS = Target.the("Menú Beneficios")
            .located(By.linkText("Beneficios"));

    public static final Target MENU_CANALES_CONTACTO = Target.the("Menú Canales de Contacto")
            .located(By.xpath("//a[contains(text(),'Canales de contacto')]"));

    public static final Target MENU_SERVICIOS_LINEA = Target.the("Menú Servicios en Línea")
            .located(By.xpath("//a[contains(text(),'Servicios en línea')]"));

    public static final Target MENU_CONSUMIDOR_FINANCIERO = Target.the("Menú Consumidor Financiero")
            .located(By.linkText("Consumidor financiero"));

    public static final Target BOTON_OFICINA_VIRTUAL = Target.the("Botón Ingreso Oficina Virtual")
            .located(By.linkText("Ingreso Oficina Virtual"));

    public static final Target PIE_PAGINA = Target.the("Pie de página")
            .located(By.tagName("footer"));

    public static final Target DIRECCION_CONTACTO = Target.the("Dirección de contacto")
            .located(By.xpath("//*[contains(text(),'Cra. 65')]"));

    public static final Target REDES_SOCIALES = Target.the("Enlaces de redes sociales")
            .located(By.cssSelector("a[href*='facebook'], a[href*='linkedin'], a[href*='youtube'], a[href*='instagram']"));

    public static final Target TITULO_PRINCIPAL = Target.the("Título principal de la página")
            .located(By.xpath("//h1 | //h2[contains(text(),'Cooperativa')]"));
}
