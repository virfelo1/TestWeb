# language: es
@CasoPrueba5 @Responsive @Alta
Característica: Validación del menú responsive y funcionalidad móvil
  Como usuario que accede desde un dispositivo móvil
  Quiero que el sitio se adapte correctamente
  Para navegar sin problemas desde mi celular

  Antecedentes:
    Dado que el usuario está en la página principal de CFA

  Escenario: Verificar adaptación responsive del sitio en móvil
    Cuando el usuario cambia el viewport a móvil de 375x667 píxeles
    Entonces el menú principal debe transformarse en menú hamburguesa
    Y el icono del menú hamburguesa debe ser visible
    Cuando el usuario hace clic en el menú hamburguesa
    Entonces el menú debe desplegarse mostrando todas las opciones
    Y las opciones del menú deben ser seleccionables
    # --- Nuevos pasos para la navegación a servicios ---
    Y navega a la sección de servicios en línea desde el menú
    Entonces el botón "Accede a la oficina virtual aquí" debe ser clickeable tras scroll
    # --------------------------------------------------
    Y todo el contenido debe adaptarse sin scroll horizontal
    Y las imágenes deben redimensionarse correctamente