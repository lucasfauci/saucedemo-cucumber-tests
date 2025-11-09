Feature: Funcionalidades principales en SauceDemo

  Como usuario de SauceDemo
  Quiero poder iniciar sesión y administrar mi carrito
  Para realizar compras de manera correcta

  Scenario: Login exitoso con credenciales válidas
    Given que estoy en la página de inicio de sesión
    When ingreso el usuario "standard_user" y la contraseña "secret_sauce"
    And hago clic en el botón de "Login"
    Then debo ser redirigido a la página de inventario
    And debo ver la lista de productos
 
  Scenario: Eliminar un producto del carrito
    Given que estoy logueado en SauceDemo
    When agrego el producto "Sauce Labs Backpack" al carrito
    And elimino el producto del carrito
    Then el carrito debe estar vacío