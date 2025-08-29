@testprecioproducto
Feature: Product - Store

Scenario Outline: Validación del precio de un producto

Given estoy en la página de la tienda
And me logueo con mi usuario "<XXX>" y clave "<YYY>"
When navego a la "<categoría>" y subcategoría "Men"
And agrego 2 unidades del primer producto al carrito
Then valido en el popup la confirmación del producto agregado
And valido en el popup que el monto total sea calculado correctamente
When finalizo la compra
Then valido el título de la página del carrito
And vuelvo a validar el cálculo de precios en el carrito

  Examples:
  |XXX                    |YYY              |categoría|
  |mononec777@skateru.com |hernamicha       |Clothes  |
  |alonsoherrera@gmail.com|123456789        |Clothes  |
  |3zsf3p87se@wyoxafp.com |912MadridQuintero|Autos    |