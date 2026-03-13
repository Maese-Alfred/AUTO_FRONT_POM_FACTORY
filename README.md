# Kudos Automation - Front-End E2E

Proyecto de automatización E2E para el módulo de Kudos, utilizando **Serenity BDD** con **Cucumber** y el patrón **Page Object Model (POM)** con **Page Factory**.

## Tecnologías

- Java 17+
- Gradle
- Serenity BDD 4.1.4
- Cucumber 7.15.0
- Selenium WebDriver (Edge)

## Prerrequisitos

- JDK 17 o superior instalado
- Gradle 8.x (o usar el wrapper incluido `gradlew`)
- Navegador Microsoft Edge instalado
- La aplicación bajo prueba corriendo en `http://localhost:5173`

## Estructura del Proyecto

```
src/test/
├── java/
│   ├── pages/                # Page Objects (POM + @FindBy)
│   │   ├── BasePage.java
│   │   ├── KudosFormPage.java
│   │   ├── KudosTablePage.java
│   │   └── NavBarPage.java
│   ├── stepdefinitions/      # Step Definitions de Cucumber
│   │   └── SendKudoStepDefinitions.java
│   └── tests/                # Runner de Cucumber
│       └── CucumberTestRunner.java
└── resources/
    ├── features/             # Escenarios Gherkin
    │   └── send_kudo.feature
    ├── serenity.conf         # Configuración de Serenity BDD
    └── junit-platform.properties
```

## Ejecución de Tests

```bash
./gradlew clean test
```

## Generación de Reportes Serenity

```bash
./gradlew aggregate
```

Los reportes se generan en `target/site/serenity/index.html`.

## Configuración del Driver

El driver del navegador se gestiona automáticamente mediante Serenity BDD (`webdriver.autodownload = true` en `serenity.conf`). No es necesario descargar drivers manualmente.
