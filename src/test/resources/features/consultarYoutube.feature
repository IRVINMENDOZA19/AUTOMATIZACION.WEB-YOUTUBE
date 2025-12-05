@consultar @web
Feature: Realizar búsqueda de un video en Youtube
  Como usuario de la pagina web
  Quiero realizar la búsqueda de un video
  Para revisar el contenido

  #Ejecucion exitosa - irvin personal
  @Escenario1 @ConsultarVideo @Happy
  Scenario Outline: "<Caso de Prueba>" El usuario reproduce el primer video al realizar una búsqueda
    Given que el usuario está en la página de web principal de Youtube
    When  el usuario hace click en el campo buscar
    And el usuario digita el titulo del video "<NombreVideo>"
    And el usuario hace click en botón buscar
    And el usuario selecciona el primer video
    Then el usuario visualiza la reproducción del primer video

    Examples:
      | Caso de Prueba | NombreVideo         |
      | CP01           | Jujutsu Kaisen OP 2 |
      | CP02           | Jujutsu Kaisen OP 1|


       # When  el usuario selecciona el tipo de documento "<Tipo Documento>"
   # And   el usuario ingresa el nombre de usuario "<Usuario>"
   # And   el usuario ingresa la contraseña "<Contraseña>"
   # And   el usuario hace clic en el botón de inicio de sesión
   # And   el usuario cierra va ventana modal informativa
   # Then  el usuario valida el mensaje de bienvenida