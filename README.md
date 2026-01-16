# Conversor de Monedas - Challenge Alura Hotel 🪙

¡Bienvenido! Este es mi proyecto de Conversor de Monedas, desarrollado como parte del programa **Oracle Next Education (ONE)** en conjunto con **Alura**. 

El programa permite realizar conversiones de divisas en tiempo real, obteniendo las tasas de cambio desde una API externa, garantizando datos actualizados y precisión en los cálculos.

## Características
- **Conversiones en tiempo real:** Conexión con la [ExchangeRate-API](https://www.exchangerate-api.com/).
- **Soporte multimoneda:** Incluye ARS (Peso Argentino), USD (Dólar), BRL (Real Brasileño), PYG (Guaraní), entre otras.
- **Interfaz amigable:** Menú interactivo por consola.
- **Robustez:** Manejo de errores (Excepciones) para evitar cierres inesperados ante entradas inválidas.
- **Formateo de precisión:** Resultados mostrados con redondeo a dos decimales.

##  Tecnologías utilizadas
- **Lenguaje:** Java 17+
- **Librería de Terceros:** [Gson 2.10.1](https://github.com/google/gson) (para el procesamiento de JSON).
- **API:** ExchangeRate-API.
- **Herramientas:** HttpClient, HttpRequest, HttpResponse.

## Estructura del Proyecto
El proyecto sigue los principios de la Programación Orientada a Objetos (POO):
- `Main`: Motor principal del programa y gestión de menús.
- `ConsultaAPI`: Clase encargada de la conexión HTTP y obtención de datos.
- `Monedas`: Clase modelo que representa una moneda y realiza los cálculos.
- `MonedaDTO`: Record utilizado para el mapeo de datos JSON.

##  Instalación y Uso
1. Clona este repositorio.
2. Asegúrate de tener instalada la librería **Gson**.
3. Obtén tu propia API Key en ExchangeRate-API.
4. Reemplaza la clave en la clase `ConsultaAPI`.
5. Ejecuta la clase `Main`.

---
Desarrollado por: **Natanael**
