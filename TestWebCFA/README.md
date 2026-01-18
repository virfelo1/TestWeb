# TestWebCFA

Proyecto de automatización de pruebas web para CFA utilizando Serenity BDD y Cucumber.

## Estructura del Proyecto

```
TestWebCFA/
├── src/
│   ├── main/
│   │   ├── java/com/cfa/automation/
│   │   │   ├── tasks/          # Tareas de automatización
│   │   │   ├── questions/      # Preguntas/Verificaciones
│   │   │   ├── interactions/   # Interacciones personalizadas
│   │   │   ├── ui/             # Page Objects
│   │   │   ├── abilities/      # Habilidades de Screenplay
│   │   │   └── utils/          # Utilidades
│   │   └── resources/
│   │       └── serenity.conf   # Configuración de Serenity
│   └── test/
│       ├── java/com/cfa/automation/
│       │   ├── runners/        # Runners de Cucumber
│       │   └── stepdefinitions/# Step definitions
│       └── resources/features/ # Features de Cucumber
└── build.gradle                # Configuración de Gradle
```

## Casos de Prueba

1. **Caso de Prueba 1**: Navegación en la página de inicio
2. **Caso de Prueba 2**: Navegación a la sección Personas
3. **Caso de Prueba 3**: Acceso a la Oficina Virtual
4. **Caso de Prueba 4**: Consulta de canales de contacto
5. **Caso de Prueba 5**: Validación de diseño responsive

## Requisitos

- Java 17 o superior
- Gradle 7.x o superior

## Ejecución

Ver `Instrucciones_Ejecucion.md` para instrucciones detalladas de ejecución.
