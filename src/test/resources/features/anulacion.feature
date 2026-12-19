Feature: Anulación de envíos en CiberEnvíos

  Background:
    Given que Ana abre CiberEnvíos
    When Ana inicia sesión con usuario "ana" y contraseña "Cibertec123"

  @anulacion
  Scenario: Anular un envío registrado correctamente
    When Ana registra un envío a Cusco
    And Ana vuelve al inicio y rastrea el envío registrado
    And Ana anula el envío
    Then el estado del envío debería ser "Anulado"

  @anulacion
  Scenario Outline: Validar que no se pueda anular un envío no registrado
    When Ana rastrea el envío con código "<codigo>"
    And Ana intenta anular el envío
    Then debería visualizar el mensaje "<mensaje>"
    And el estado del envío debería mantenerse como "<estado>"

    Examples:
      | codigo     | mensaje                                  | estado     |
      | ENV-204518 | Solo se puede anular un envío registrado | En camino  |
      | ENV-198342 | Solo se puede anular un envío registrado | Entregado  |
      | ENV-201877 | El envío ya está anulado                 | Anulado    |