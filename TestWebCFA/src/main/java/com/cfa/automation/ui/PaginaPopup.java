package com.cfa.automation.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaPopup {
    // Basado en tu captura de inspección de elementos
    public static final Target BOTON_CERRAR_POPUP = Target.the("Botón cerrar popup de Elementor")
            .locatedBy(".dialog-close-button, .elementor-authorize-ut-buttons, [aria-label='Close']");
}