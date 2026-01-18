package com.cfa.automation.ui;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class PaginaOficinaVirtual extends PageObject {
    public static final Target ACCESO_OFICINA_VIRTUAL = Target.the("Acceso Oficina Virtual")
            .locatedBy("//a[contains(text(), 'Oficina Virtual')]");
}
