# language: es
@CasoPrueba4 @CanalesContacto @Media
Característica: Verificación de información de contacto
  Como usuario que necesita contactar a CFA
  Quiero encontrar fácilmente la información de contacto
  Para comunicarme con la cooperativa

  Antecedentes:
    Dado que el usuario está en la página principal de CFA

  Escenario: Consultar líneas de atención disponibles
    Cuando el usuario accede a "Canales de contacto" y selecciona "Líneas de atención"
    Entonces debe mostrarse la línea de Antioquia "604 444 18 27"
    Y debe mostrarse la línea única nacional "604 232 00 11"
    Y debe mostrarse el número de Barranquilla "605 3197905"
    Y debe mostrarse el número de Bogotá "601 4823353"
    Y debe mostrarse el número de Cali "602 3860050"
    Y debe mostrarse la dirección "Cra. 65 # 48-162"
    Y los números telefónicos deben tener formato correcto
