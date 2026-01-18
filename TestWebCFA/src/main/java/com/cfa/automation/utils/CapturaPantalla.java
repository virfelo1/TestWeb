package com.cfa.automation.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class CapturaPantalla {

    public static String capturar(WebDriver driver, String nombreCaso) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String nombreArchivo = nombreCaso + "_" + timestamp + ".png";
        String rutaCompleta = Constantes.SCREENSHOTS_PATH + nombreArchivo;

        try {
            // Crear directorio si no existe
            File directorio = new File(Constantes.SCREENSHOTS_PATH);
            if (!directorio.exists()) {
                directorio.mkdirs();
            }

            // Capturar screenshot
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destino = new File(rutaCompleta);
            FileHandler.copy(screenshot, destino);

            System.out.println("Screenshot capturado: " + rutaCompleta);
            return rutaCompleta;

        } catch (IOException e) {
            System.err.println("Error al capturar screenshot: " + e.getMessage());
            return null;
        }
    }

    public static void capturarPorPaso(WebDriver driver, String nombreCaso, int numeroPaso) {
        String nombreCompleto = String.format("%s_paso_%02d", nombreCaso, numeroPaso);
        capturar(driver, nombreCompleto);
    }
}
