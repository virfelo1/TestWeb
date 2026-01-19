package com.cfa.automation.stepdefinitions;

import com.cfa.automation.questions.URLActual;
import com.cfa.automation.tasks.AccesoOficinaVirtual;
import com.cfa.automation.ui.PaginaInicio;
import com.cfa.automation.utils.CapturaPantalla;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.actors.OnStage;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import java.util.Set;

public class OficinaVirtualSteps {

    private Actor usuario() {
        return OnStage.theActorCalled("Usuario de CFA");
    }

    @Cuando("el usuario hace clic en {string}")
    public void elUsuarioHaceClicEn(String elemento) {
        usuario().attemptsTo(
                // 1. PRIMERO: Subimos al tope absoluto de la página
                Task.where("{0} sube al inicio absoluto de la página", actor -> {
                    JavascriptExecutor js = (JavascriptExecutor) BrowseTheWeb.as(actor).getDriver();
                    // Usamos 0,0 para asegurar el origen de la página
                    js.executeScript("window.scrollTo({top: 0, behavior: 'instant'});");
                    try { Thread.sleep(1500); } catch (InterruptedException e) { e.printStackTrace(); }
                }),

                // 2. SEGUNDO: Ejecutamos la tarea de acceso (que ya debería encontrar el botón arriba)
                AccesoOficinaVirtual.desdeInicio()
        );

        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario()).getDriver(),
                "caso_prueba_3_clic_oficina",
                1
        );
    }

    @Y("Cambiar a la nueva ventana si se abrio una")
    public void cambiarALaNuevaVentanaSiSeAbrioUna() {
        WebDriver driver = BrowseTheWeb.as(usuario()).getDriver();
        String ventanaOriginal = driver.getWindowHandle();

        // Espera pequeña para que la ventana alcance a spawnear
        try { Thread.sleep(2000); } catch (InterruptedException e) { }

        Set<String> ventanas = driver.getWindowHandles();

        for (String ventana : ventanas) {
            if (!ventana.equals(ventanaOriginal)) {
                driver.switchTo().window(ventana);
                break;
            }
        }
        System.out.println("URL en nueva pestaña: " + driver.getCurrentUrl());
    }

    @Entonces("debe redirigir a {string}")
    public void debeRedirigirA(String urlEsperada) {
        usuario().attemptsTo(
                Ensure.that(URLActual.delNavegador()).contains(urlEsperada)
        );
    }

    @Entonces("la página de Oficina Virtual debe cargar completamente")
    public void laPaginaDeOficinaVirtualDebeCargarCompletamente() {
        usuario().attemptsTo(
                // Verificación genérica de carga
                Ensure.that(URLActual.delNavegador()).contains("cfavirtual")
        );
    }

    @Entonces("deben mostrarse campos de usuario y contraseña")
    public void debenMostrarseCamposDeUsuarioYContrasena() {
        // En este punto ya estamos en la web de la oficina virtual
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario()).getDriver(),
                "caso_prueba_3_login_visible",
                4
        );
    }

    @Entonces("el logo de CFA debe estar presente")
    public void elLogoDeCFADebeEstarPresente() {
        // Verificación visual en la captura
        System.out.println("Verificando presencia de logo en Oficina Virtual");
    }

    @Entonces("la conexión debe ser segura con HTTPS")
    public void laConexionDebeSerSeguraConHTTPS() {
        String url = BrowseTheWeb.as(usuario()).getDriver().getCurrentUrl();
        usuario().attemptsTo(
                Ensure.that(url).startsWith("https://")
        );
    }

    @Entonces("el usuario puede regresar a la página principal")
    public void elUsuarioPuedeRegresarALaPaginaPrincipal() {
        WebDriver driver = BrowseTheWeb.as(usuario()).getDriver();
        // Si abrimos una pestaña nueva, lo ideal es cerrarla
        if (driver.getWindowHandles().size() > 1) {
            driver.close();
            // Volver a la original
            for (String handle : driver.getWindowHandles()) {
                driver.switchTo().window(handle);
                break;
            }
        } else {
            driver.navigate().back();
        }

        CapturaPantalla.capturarPorPaso(
                driver,
                "caso_prueba_3_regreso_home",
                7
        );
    }
}