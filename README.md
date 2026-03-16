# Proyecto de Automatización - NTT DATA QA Innovation Lab

## Descripción
Este proyecto automatiza el flujo de compra y validaciones de usuario en la tienda online "My Store" utilizando el patrón de diseño **Page Object Model (POM)**.

## Tecnologías Utilizadas
* **Java 17**
* **Selenium WebDriver 4.10.0**
* **Cucumber** (Gherkin para la definición de escenarios)
* **JUnit** (Para la ejecución y aserciones)
* **Maven** (Gestión de dependencias)

## Escenarios de Prueba
El archivo `Store.feature` contiene los siguientes escenarios bajo el tag `@Regresion`:
1. **Validación del precio de un producto:** Flujo completo desde el login hasta la validación de precios en el carrito.
2. **Intento de login con clave incorrecta:** Validación de mensajes de error de autenticación.
3. **Navegación a categoría inexistente:** Prueba de robustez que valida el fallo esperado ante elementos no encontrados.

## Instrucciones de Ejecución
1. Clonar el repositorio.
2. Asegurarse de tener instalado el JDK 17 y Maven.
3. Colocar el `chromedriver.exe` correspondiente a su versión de Chrome en la carpeta `drivers/`.
4. Ejecutar los tests desde la clase `CucumberTestSuite` ubicada en `src/test/java/com/nttdata/runner/`.

## Reportes
Los reportes se generan automáticamente en la carpeta `target/` tras la ejecución:
* `cucumber-report.html` (Reporte visual interactivo).