Feature: Prueba técnica automatización – Ingeniero de automatización

  @Prueba
  Scenario: Reserva de una cita seleccionando una fecha en el calendario
    Given Cambiar al iframe donde se encuentra el calendario y hacer clic en el campo de seleccion de fecha.
    When Seleccionar el dia 15 del mes actual.
    Then Validar que la fecha seleccionada aparece en el campo de texto.

  @Prueba
  Scenario: Selección de una fecha específica en un mes diferente
    Given Cambiar al iframe donde se encuentra el calendario y hacer clic en el campo de seleccion de fecha.
    When Navegar hasta el proximo mes y seleccionar el dia 10 del proximo mes.
    Then Validar que la fecha seleccionada aparece en el campo de texto.

  @Prueba
  Scenario: Validación de campo bloqueado
    Given Intentar ingresar una fecha manualmente en el campo de texto.
    Then Validar que no se permite la edicion manual y que solo es posible seleccionar una fecha desde el calendario.