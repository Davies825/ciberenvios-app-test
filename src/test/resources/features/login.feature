Feature: Inicio de sesión en CiberEnvíos

  @login
  Scenario: Iniciar sesión correctamente
    Given que Ana abre CiberEnvíos
    When Ana inicia sesión con usuario "ana" y contraseña "Cibertec123"
    Then debería ingresar a la pantalla principal

  @login
  Scenario Outline: Validar credenciales incorrectas o vacías
    Given que Ana abre CiberEnvíos
    When Ana inicia sesión con usuario "<usuario>" y contraseña "<clave>"
    Then debería permanecer en el login

    Examples:
      | usuario | clave       |
      |         | Cibertec123 |
      | ana     |             |
      | ana     | incorrecta  |

  @login
  Scenario: Rastrear un envío registrado
    Given que Ana abre CiberEnvíos
    When Ana inicia sesión con usuario "ana" y contraseña "Cibertec123"
    And Ana rastrea el envío con código "ENV-204518"
    Then el envío debería aparecer como registrado