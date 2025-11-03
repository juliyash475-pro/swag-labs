Feature: Compra exitosa de productos en SauceDemo para facilitar la adquisición eficiente y segura

  Como usuario de SauceDemo
  Quiero realizar una compra completa de un producto
  Para recibir la confirmación de mi pedido exitosamente

  Scenario Outline: Un usuario realiza una compra completa y recibe confirmación de su pedido
    Given el usuario "<username>" accede a la web de SauceDemo
    When inicia sesión con la contraseña "<password>"
    And agrega el producto "<product>" al carrito
    And navega al carrito y pulsa el botón "Checkout"
    And completa los datos de envío: "<first_name>", "<last_name>" y "<zip_code>"
    And confirma los datos en la página de resumen
    And finaliza la compra
    Then se verifica el mensaje de confirmación "<confirmation_message>"

    Examples:
      | username      | password     | product              | first_name | last_name | zip_code | confirmation_message       |
      | standard_user | secret_sauce | Sauce Labs Backpack  | Juan       | Pérez     | 110011   | THANK YOU FOR YOUR ORDER   |
