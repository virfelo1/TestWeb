# language: es
@CasoPrueba2 @Personas @Alta
Característica: Validación de navegación al módulo de Personas
  Como usuario interesado en productos financieros
  Quiero acceder a la sección de Personas
  Para conocer los productos de ahorro y crédito disponibles

  Antecedentes:
    Dado que el usuario está en la página principal de CFA

  Escenario: Navegar a la sección Personas y verificar productos
    Y cierra el popup publicitario si aparece
    Cuando el usuario hace clic en el menú "Personas"
    Entonces la página debe redirigir a "https://www.cfa.com.co/personas/"
    Y la sección de "Ahorro" debe ser visible
    Y deben mostrarse al menos 2 productos de ahorro
    Y la sección de "Crédito" debe ser visible
    Y deben mostrarse al menos 2 productos de crédito
    Y los botones de acción deben estar visibles
    Y el diseño debe ser responsive