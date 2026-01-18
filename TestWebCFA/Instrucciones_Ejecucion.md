# Instrucciones de Ejecución - TestWebCFA

## Requisitos Previos

1. **Java JDK 17 o superior**
   - Verificar instalación: `java -version`

2. **Gradle 7.x o superior**
   - El proyecto incluye Gradle Wrapper, no es necesario instalarlo por separado

## Ejecutar las Pruebas

### Ejecutar todas las pruebas

```bash
./gradlew clean test
```

En Windows:
```bash
gradlew.bat clean test
```

### Ejecutar un caso de prueba específico

```bash
./gradlew clean test -Dcucumber.filter.tags="@caso_prueba_1"
```

### Ejecutar en modo headless

Editar `src/main/resources/serenity.conf` y cambiar:
```
headless.mode = true
```

### Ejecutar en un entorno específico

Modificar la propiedad `webdriver.base.url` en `serenity.conf` según el entorno deseado.

## Ver Reportes

Después de la ejecución, los reportes de Serenity se generan en:
```
build/reports/serenity/index.html
```

Abrir este archivo en un navegador para ver el reporte completo.

## Configuración del Driver

El proyecto utiliza WebDriverManager para gestionar los drivers automáticamente. Asegúrese de tener conexión a internet en la primera ejecución.

## Solución de Problemas

- Si hay problemas con ChromeDriver, verificar que Chrome esté actualizado
- Verificar que el archivo `serenity.conf` esté en `src/main/resources/`
- Asegurarse de que todas las dependencias se descargaron correctamente: `./gradlew build --refresh-dependencies`
