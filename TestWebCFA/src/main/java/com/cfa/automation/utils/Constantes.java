package com.cfa.automation.utils;

public class Constantes {

    // URLs
    public static final String URL_BASE = "https://www.cfa.com.co/";
    public static final String URL_PERSONAS = "https://www.cfa.com.co/personas/";
    public static final String URL_OFICINA_VIRTUAL = "https://cfavirtual.com.co/home";

    // Timeouts
    public static final int TIMEOUT_CORTO = 5;
    public static final int TIMEOUT_MEDIO = 10;
    public static final int TIMEOUT_LARGO = 15;

    // Información de Contacto
    public static final String DIRECCION_PRINCIPAL = "Cra. 65 # 48-162";
    public static final String LINEA_ANTIOQUIA = "604 444 18 27";
    public static final String LINEA_NACIONAL = "604 232 00 11";
    public static final String TELEFONO_BARRANQUILLA = "605 3197905";
    public static final String TELEFONO_BOGOTA = "601 4823353";
    public static final String TELEFONO_CALI = "602 3860050";

    // Viewport Móvil
    public static final int MOBILE_WIDTH = 375;
    public static final int MOBILE_HEIGHT = 667;

    // Rutas de Screenshots
    public static final String SCREENSHOTS_PATH = "target/screenshots/";

    private Constantes() {
        throw new IllegalStateException("Clase de constantes");
    }
}
