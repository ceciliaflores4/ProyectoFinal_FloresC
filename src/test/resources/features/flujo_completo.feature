Feature: Flujo completo en OrangeHRM

  Scenario: Login exitoso
    Given el usuario navega a la pagina de login
    When ingresa usuario "Admin" y contrasena "admin123"
    Then deberia ver el dashboard

  Scenario: Buscar empleado
    Given el usuario navega a la pagina de login
    When ingresa usuario "Admin" y contrasena "admin123"
    And navega al modulo PIM
    Then deberia estar en la pagina PIM
    When busca al empleado "John"
    Then deberia ver resultados en la tabla

  Scenario Outline: Flujo completo E2E
    Given el usuario navega a la pagina de login
    When ingresa usuario "Admin" y contrasena "admin123"
    And navega al modulo PIM
    When busca al empleado "John"
    Then deberia ver resultados en la tabla
    And hace logout
    Then deberia volver a la pagina de login
