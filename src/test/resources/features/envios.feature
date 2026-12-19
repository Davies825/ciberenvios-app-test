Feature: Registro de envíos en CiberEnvíos

  @envios
  Scenario: Registrar un envío correctamente
    Given que Ana abre CiberEnvíos
    When Ana inicia sesión con usuario "ana" y contraseña "Cibertec123"
    And Ana registra un envío a Cusco
    Then debería visualizar el comprobante del envío
    And el monto del envío debería ser "S/ 33.30"

    And Ana vuelve al inicio y rastrea el envío registrado
    Then el envío recién registrado debería aparecer correctamente