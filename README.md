# Pruebas SauceDemo: Selenium y Cypress

Estructura creada por proyecto y lenguaje:

- `Selenium/python`: script en Python con Selenium.
- `Selenium/java`: proyecto Maven en Java con Selenium.
- `Cypress`: proyecto Cypress (JavaScript).

## 1) Selenium Python

Ubicacion del test:

- `Selenium/python/test_saucedemo_selenium.py`

Comando:

```bash
/home/chema/Desktop/testinJava/.venv/bin/python Selenium/python/test_saucedemo_selenium.py
```

## 2) Selenium Java (Maven)

Archivo principal del test:

- `Selenium/java/src/test/java/com/saucedemo/SauceDemoCartTest.java`

Comandos:

```bash
cd Selenium/java
mvn test
```

## 3) Cypress

Archivo del test:

- `Cypress/cypress/e2e/saucedemo_cart.cy.js`

Comandos:

```bash
cd Cypress
npm install
npm test
```

Cada prueba:

- hace login en `https://www.saucedemo.com`
- agrega 4 articulos al carrito
- imprime resultados en consola
