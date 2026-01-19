# language: es
@CasoPrueba3 @OficinaVirtual @Alta
Característica: Validación de acceso a la Oficina Virtual
  Como usuario registrado de CFA
  Quiero acceder a la Oficina Virtual
  Para realizar operaciones bancarias en línea

  Antecedentes:
    Dado que el usuario está en la página principal de CFA

  Escenario: Acceder a la Oficina Virtual desde el botón de inicio
    Cuando el usuario hace clic en "Ingreso Oficina Virtual"
    Y Cambiar a la nueva ventana si se abrio una
    Entonces debe redirigir a "https://cfavirtual.com.co/home"
    Y la página de Oficina Virtual debe cargar completamente
    Y deben mostrarse campos de usuario y contraseña
    Y el logo de CFA debe estar presente
    Y la conexión debe ser segura con HTTPS
    Y el usuario puede regresar a la página principal