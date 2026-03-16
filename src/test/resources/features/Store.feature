@Regresion
Feature: Product - Store

  @EscenarioExitoso
  Scenario: Validación del precio de un producto
    Given estoy en la página de la tienda
    And me logueo con mi usuario "edisson_mg97@hotmail.com" y clave "Jm123456789@"
    When navego a la categoria "Clothes" y subcategoria "Men"
    And agrego 2 unidades del primer producto al carrito
    Then valido en el popup la confirmación del producto agregado
    And valido en el popup que el monto total sea calculado correctamente
    When finalizo la compra
    Then valido el titulo de la pagina del carrito
    And vuelvo a validar el calculo de precios en el carrito

  @EscenarioLoginInvalido
  Scenario: Intento de login con clave incorrecta
    Given estoy en la página de la tienda
    And me logueo con mi usuario "juan@hotmail.com" y clave "ClaveIncorrecta123"
    Then valido que aparezca un error de autenticación

  @EscenarioCategoriaInexistente
  Scenario: Navegación a categoría que no existe
    Given estoy en la página de la tienda
    And me logueo con mi usuario "edisson_mg97@hotmail.com" y clave "Jm123456789@"
    When navego a la categoria "Autos" y subcategoria "Deportivos"
    Then la automatización debe fallar al no encontrar la categoría