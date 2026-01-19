package com.cfa.automation.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class MenuNavegacion {

    public static final Target MENU_HAMBURGUESA = Target.the("Icono Menú Hamburguesa")
            .locatedBy(".elementor-menu-toggle"); // Clase común en sitios CFA / Elementor

    public static final Target CONTENEDOR_MENU_DESPLEGADO = Target.the("Contenedor menú móvil")
            .locatedBy("//nav[contains(@class,'elementor-nav-menu--dropdown')] | //ul[contains(@id,'menu-1-')]");

    public static Target OPCION_MENU_MOVIL(String nombreOpcion) {
        return Target.the("Opción de menú: " + nombreOpcion)
                .locatedBy("//ul[contains(@class,'elementor-nav-menu--dropdown')]//a[contains(text(),'{0}')]");
    }

    public static final Target SUBMENU_LINEAS = Target.the("Submenú Líneas de atención")
            .locatedBy("//a[contains(text(),'Líneas de atención')]");

    public static final Target SUBMENU_HORARIOS = Target.the("Submenú Horarios de Oficina")
            .located(By.linkText("Horarios de Oficina"));

    public static final Target INFORMACION_CONTACTO = Target.the("Información de contacto")
            .located(By.xpath("//*[contains(text(),'604') or contains(text(),'Línea')]"));
}