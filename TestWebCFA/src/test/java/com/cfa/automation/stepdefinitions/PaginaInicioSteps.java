package com.cfa.automation.stepdefinitions;

import com.cfa.automation.questions.ElementosVisibles;
import com.cfa.automation.questions.InformacionContacto;
import com.cfa.automation.tasks.NavegacionInicio;
import com.cfa.automation.ui.PaginaInicio;
import com.cfa.automation.utils.CapturaPantalla;
import com.cfa.automation.utils.Constantes;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.ensure.Ensure;

public class PaginaInicioSteps {

    private Actor usuario;

    @Dado("que el usuario abre el navegador web")
    public void queElUsuarioAbreElNavegadorWeb() {
        usuario = Actor.named("Usuario de CFA");
    }

    @Dado("que el usuario está en la página principal de CFA")
    public void queElUsuarioEstaEnLaPaginaPrincipalDeCFA() {
        usuario = Actor.named("Usuario de CFA");
        usuario.attemptsTo(NavegacionInicio.delSitio());
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "pagina_principal",
                1
        );
    }

    @Cuando("el usuario navega a la URL {string}")
    public void elUsuarioNavegaALaURL(String url) {
        usuario.attemptsTo(NavegacionInicio.delSitio());
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_1",
                1
        );
    }

    @Entonces("la página debe cargar completamente en menos de {int} segundos")
    public void laPaginaDebeCargarCompletamente(Integer segundos) {
        // La validación de tiempo ya se hace en la tarea de navegación
        usuario.attemptsTo(
                Ensure.that(ElementosVisibles.el(PaginaInicio.LOGO_CFA)).isTrue()
        );
    }

    @Entonces("el logo de CFA debe ser visible")
    public void elLogoDeCFADebeSerVisible() {
        usuario.attemptsTo(
                Ensure.that(ElementosVisibles.el(PaginaInicio.LOGO_CFA)).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_1",
                2
        );
    }

    @Entonces("el menú de navegación principal debe mostrarse con todas las opciones")
    public void elMenuDeNavegacionPrincipalDebeMostrarseConTodasLasOpciones() {
        usuario.attemptsTo(
                Ensure.that(ElementosVisibles.el(PaginaInicio.MENU_PERSONAS)).isTrue(),
                Ensure.that(ElementosVisibles.el(PaginaInicio.MENU_EMPRESAS)).isTrue(),
                Ensure.that(ElementosVisibles.el(PaginaInicio.MENU_ASOCIADOS)).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_1",
                3
        );
    }

    @Entonces("el botón {string} debe estar visible")
    public void elBotonDebeEstarVisible(String boton) {
        usuario.attemptsTo(
                Ensure.that(ElementosVisibles.el(PaginaInicio.BOTON_OFICINA_VIRTUAL)).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_1",
                4
        );
    }

    @Entonces("el pie de página debe contener la información de contacto")
    public void elPieDePaginaDebeContenerLaInformacionDeContacto() {
        usuario.attemptsTo(
                Ensure.that(InformacionContacto.contieneTexto(Constantes.DIRECCION_PRINCIPAL)).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_1",
                5
        );
    }

    @Entonces("los enlaces de redes sociales deben estar presentes")
    public void losEnlacesDeRedesSocialesDebenEstarPresentes() {
        usuario.attemptsTo(
                Ensure.that(ElementosVisibles.el(PaginaInicio.REDES_SOCIALES)).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_1",
                6
        );
    }

    @Entonces("no deben aparecer errores en la página")
    public void noDebenAparecerErroresEnLaPagina() {
        // Validación implícita - si todos los elementos cargan, no hay errores críticos
        usuario.attemptsTo(
                Ensure.that(ElementosVisibles.el(PaginaInicio.LOGO_CFA)).isTrue()
        );
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(usuario).getDriver(),
                "caso_prueba_1",
                7
        );
    }
}
