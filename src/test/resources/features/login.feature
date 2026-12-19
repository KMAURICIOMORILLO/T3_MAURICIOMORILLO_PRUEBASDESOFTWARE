@login
Feature: Inicio de sesión en CiberEnvíos

  Scenario: Ingreso exitoso
    Given que Ana abre CiberEnvíos
    When Ana inicia sesión con el usuario "ana" y la contraseña "Cibertec123"
    Then debería ver en el inicio el saludo "Hola, Ana Flores"

  Scenario Outline: Validaciones del inicio de sesión
    Given que Ana abre CiberEnvíos
    When Ana inicia sesión con el usuario "<usuario>" y la contraseña "<clave>"
    Then debería ver el mensaje "<mensaje>"
    And debería seguir en el login

    Examples:
      | usuario | clave       | mensaje                      |
      |         | Cibertec123 | El usuario es obligatorio    |
      | ana     |             | La contraseña es obligatoria |
      | ana     | Clave0000   | Credenciales inválidas       |
