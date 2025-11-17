# Conversor de Monedas

Descripción
-----------
Pequeña aplicación Java para convertir montos entre distintas monedas. El proyecto está bajo el directorio `src/` y contiene las clases principales `JSONExchange.java` y `Main.java`.

Funcionalidades
---------------
- Convertir un monto de una moneda origen a una moneda destino.
- Parsear tipos de cambio desde una representación JSON (clase `JSONExchange`).
- Interfaz simple desde `Main` (entrada por consola) para solicitar el monto y monedas a convertir.


Cómo funciona
---------------------
- `Main` solicita por consola los datos necesarios.
- `JSONExchange`  parsea la tasa de cambio correspondiente entre moneda origen y destino.
- El resultado se calcula como `monto * tasa` y se muestra en consola.
