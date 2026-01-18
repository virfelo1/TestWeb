# language: es
@CasoPrueba1 @PaginaInicio @Alta
Característica: Verificación de carga y elementos principales de la página de inicio
  Como usuario del sitio CFA
  Quiero que la página principal cargue correctamente
  Para poder acceder a todos los servicios del sitio web

  Antecedentes:
    Dado que el usuario abre el navegador web

  @Smoke
  Escenario: Verificar carga completa de la página de inicio
    Cuando el usuario navega a la URL "https://www.cfa.com.co/"
    Y cierra el popup publicitario si aparece
    Entonces la página debe cargar completamente en menos de 10 segundos
    Y el logo de CFA debe ser visible
    Y el menú de navegación principal debe mostrarse con todas las opciones
    Y el botón "Ingreso Oficina Virtual" debe estar visible
    Y el pie de página debe contener la información de contacto
    Y los enlaces de redes sociales deben estar presentes
    Y no deben aparecer errores en la página