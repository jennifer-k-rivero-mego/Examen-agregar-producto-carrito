Feature: Agregar producto al carrito de compras

  @agregar_producto
  Scenario Outline: Agregar <unidades> unidad(es) del producto "<producto>" al carrito
    Given que el usuario esta en la pantalla de productos
    When agrega <unidades> unidades del producto "<producto>" al carrito
    Then deberia ver <unidades> unidades del producto "<producto>" en el carrito de compras


    Examples:
      | producto                  | unidades |
      | Sauce Labs Backpack       | 1        |
      | Sauce Labs Bolt T-Shirt   | 1        |
      | Sauce Labs Fleece Jacket  | 2        |
      | Sauce Labs Bike Light     | 2        |



