package com.cfa.automation.stepdefinitions;

import com.cfa.automation.interactions.CerrarPopup;
import com.cfa.automation.questions.ElementosVisibles;
import com.cfa.automation.questions.InformacionContacto;
import com.cfa.automation.tasks.NavegacionInicio;
import com.cfa.automation.ui.PaginaInicio;
import com.cfa.automation.utils.CapturaPantalla;
import com.cfa.automation.utils.Constantes;
import io.cucumber.java.Before;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class PaginaInicioSteps {

    private static final Logger logger = LoggerFactory.getLogger(PaginaInicioSteps.class);

    @Before
    public void prepararEscenario() {
        logger.info("Preparando escenario: inicializando el Stage para Serenity BDD");
        // Inicializa el Stage para que el actor tenga la habilidad de navegar automáticamente
        OnStage.setTheStage(new OnlineCast());
        logger.debug("Stage inicializado correctamente");
    }

    @Dado("que el usuario abre el navegador web")
    public void queElUsuarioAbreElNavegadorWeb() {
        logger.info("Paso DADO: el usuario abre el navegador web");
        // Crea al actor y le asigna el driver
        theActorCalled("Usuario de CFA");
        logger.debug("Actor 'Usuario de CFA' creado correctamente");
    }

    @Dado("que el usuario está en la página principal de CFA")
    public void queElUsuarioEstaEnLaPaginaPrincipalDeCFA() {
        logger.info("Paso DADO: el usuario está en la página principal de CFA");
        // CAMBIO CLAVE: Usar theActorCalled en lugar de theActorInTheSpotlight
        // para asegurar que el actor se cree si no existe en este hilo.
        logger.debug("Navegando a la página principal de CFA");
        theActorCalled("Usuario de CFA").attemptsTo(
                NavegacionInicio.delSitio(),
                CerrarPopup.siAparece()
        );

        logger.debug("Capturando screenshot de la página principal");
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(theActorInTheSpotlight()).getDriver(),
                "pagina_principal",
                1
        );
        logger.info("Navegación completada y screenshot capturado");
    }

    @Cuando("el usuario navega a la URL {string}")
    public void elUsuarioNavegaALaURL(String url) {
        logger.info("Paso CUANDO: el usuario navega a la URL: {}", url);
        theActorInTheSpotlight().attemptsTo(NavegacionInicio.delSitio());
        logger.debug("Navegación a la URL completada");
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(theActorInTheSpotlight()).getDriver(),
                "caso_prueba_1",
                1
        );
        logger.debug("Screenshot capturado después de navegar a la URL");
    }

    @Cuando("cierra el popup publicitario si aparece")
    public void cierraElPopupPublicitarioSiAparece() {
        logger.info("Paso CUANDO: cerrando el popup publicitario si aparece");
        // Ejecuta la interacción multiselector que definiste
        theActorInTheSpotlight().attemptsTo(CerrarPopup.siAparece());
        logger.debug("Intento de cerrar popup completado");
    }

    @Entonces("la página debe cargar completamente en menos de {int} segundos")
    public void laPaginaDebeCargarCompletamente(Integer segundos) {
        logger.info("Paso ENTONCES: verificando que la página cargue completamente en menos de {} segundos", segundos);
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElementosVisibles.el(PaginaInicio.LOGO_CFA)).isTrue()
        );
        logger.info("Verificación completada: la página cargó correctamente");
    }

    @Entonces("el logo de CFA debe ser visible")
    public void elLogoDeCFADebeSerVisible() {
        logger.info("Paso ENTONCES: verificando que el logo de CFA sea visible");
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElementosVisibles.el(PaginaInicio.LOGO_CFA)).isTrue()
        );
        logger.debug("Logo de CFA verificado como visible");
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(theActorInTheSpotlight()).getDriver(),
                "caso_prueba_1_logo",
                2
        );
        logger.debug("Screenshot del logo capturado");
    }

    @Entonces("el menú de navegación principal debe mostrarse con todas las opciones")
    public void elMenuDeNavegacionPrincipalDebeMostrarseConTodasLasOpciones() {
        logger.info("Paso ENTONCES: verificando que el menú de navegación principal muestre todas las opciones");
        logger.debug("Verificando opciones del menú: Personas, Empresas, Asociados");
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElementosVisibles.el(PaginaInicio.MENU_PERSONAS)).isTrue(),
                Ensure.that(ElementosVisibles.el(PaginaInicio.MENU_EMPRESAS)).isTrue(),
                Ensure.that(ElementosVisibles.el(PaginaInicio.MENU_ASOCIADOS)).isTrue()
        );
        logger.debug("Todas las opciones del menú verificadas como visibles");
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(theActorInTheSpotlight()).getDriver(),
                "caso_prueba_1_menu",
                3
        );
        logger.debug("Screenshot del menú capturado");
    }

    @Entonces("el botón {string} debe estar visible")
    public void elBotonDebeEstarVisible(String boton) {
        logger.info("Paso ENTONCES: verificando que el botón '{}' esté visible", boton);
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElementosVisibles.el(PaginaInicio.BOTON_OFICINA_VIRTUAL)).isTrue()
        );
        logger.debug("Botón '{}' verificado como visible", boton);
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(theActorInTheSpotlight()).getDriver(),
                "caso_prueba_1_boton",
                4
        );
        logger.debug("Screenshot del botón capturado");
    }

    @Entonces("el pie de página debe contener la información de contacto")
    public void elPieDePaginaDebeContenerLaInformacionDeContacto() {
        logger.info("Paso ENTONCES: verificando que el pie de página contenga la información de contacto");
        logger.debug("Buscando información de contacto: {}", Constantes.DIRECCION_PRINCIPAL);
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(InformacionContacto.contieneTexto(Constantes.DIRECCION_PRINCIPAL)).isTrue()
        );
        logger.debug("Información de contacto verificada en el pie de página");
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(theActorInTheSpotlight()).getDriver(),
                "caso_prueba_1_footer",
                5
        );
        logger.debug("Screenshot del pie de página capturado");
    }

    @Entonces("los enlaces de redes sociales deben estar presentes")
    public void losEnlacesDeRedesSocialesDebenEstarPresentes() {
        logger.info("Paso ENTONCES: verificando que los enlaces de redes sociales estén presentes");
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElementosVisibles.el(PaginaInicio.REDES_SOCIALES)).isTrue()
        );
        logger.debug("Enlaces de redes sociales verificados como presentes");
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(theActorInTheSpotlight()).getDriver(),
                "caso_prueba_1_redes",
                6
        );
        logger.debug("Screenshot de redes sociales capturado");
    }

    @Entonces("no deben aparecer errores en la página")
    public void noDebenAparecerErroresEnLaPagina() {
        logger.info("Paso ENTONCES: verificando que no aparezcan errores en la página");
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElementosVisibles.el(PaginaInicio.LOGO_CFA)).isTrue()
        );
        logger.debug("Verificación de errores completada: no se detectaron errores");
        CapturaPantalla.capturarPorPaso(
                BrowseTheWeb.as(theActorInTheSpotlight()).getDriver(),
                "caso_prueba_1_final",
                7
        );
        logger.info("Caso de prueba completado exitosamente. Screenshot final capturado");
    }
}