package com.cfa.automation.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class MenuNavegacion {

    public static final Target MENU_HAMBURGUESA = Target.the("Icono de menú hamburguesa")
            .located(By.cssSelector("button.menu-toggle, .navbar-toggle, .mobile-menu-toggle, [class*='hamburger']"));

    public static final Target MENU_DESPLEGABLE = Target.the("Menú desplegable móvil")
            .located(By.cssSelector(".mobile-menu, .nav-menu.active, [class*='mobile-nav']"));

    public static final Target SUBMENU_LINEAS_ATENCION = Target.the("Submenú Líneas de Atención")
            .located(By.linkText("Líneas de atención"));

    public static final Target SUBMENU_HORARIOS = Target.the("Submenú Horarios de Oficina")
            .located(By.linkText("Horarios de Oficina"));

    public static final Target INFORMACION_CONTACTO = Target.the("Información de contacto")
            .located(By.xpath("//*[contains(text(),'604') or contains(text(),'Línea')]"));
}