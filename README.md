# Rentenauskunft Demo – Spring Boot, Selenide, Cucumber

Übungsprojekt für Testautomatisierung in Java. Eine kleine Spring-Boot-Anwendung (Webseite + REST-Schnittstelle) wird auf drei Arten getestet:

| Testart | Werkzeug | Datei |
|---|---|---|
| Non-GUI (REST) | REST Assured + JUnit 5 | `src/test/java/.../api/RentenApiTest.java` |
| GUI | Selenide + JUnit 5 | `src/test/java/.../ui/StartSeiteSelenideTest.java` |
| GUI, BDD | Cucumber (Gherkin auf Deutsch) + Selenide | `src/test/resources/features/rentenauskunft.feature` und `src/test/java/.../cucumber/` |

Alle Tests starten die Anwendung selbst über `@SpringBootTest` auf einem freien Port. Man muss sie also nicht vorher von Hand starten.

## Einmalig einrichten (Windows)

1. **JDK 21** installieren, z. B. Eclipse Temurin 21 von adoptium.net. Im Installer **„Set JAVA_HOME variable“** anhaken.
2. **VS Code** öffnen, den Projektordner öffnen (Datei › Ordner öffnen). VS Code schlägt die Erweiterungen aus `.vscode/extensions.json` vor – installieren:
   - *Extension Pack for Java* (Microsoft)
   - *Cucumber (Gherkin) Full Support* (Syntax und Sprung von Feature-Zeile zum Java-Step)
3. **Chrome** muss installiert sein. Den passenden ChromeDriver lädt Selenium automatisch (Selenium Manager).
4. Maven muss **nicht** installiert werden: Das Projekt bringt den Maven Wrapper mit (`mvnw.cmd`). Beim ersten Start lädt er Maven und alle Bibliotheken herunter – das dauert einige Minuten.

## Tests starten

Im VS-Code-Terminal (PowerShell):

```powershell
.\mvnw.cmd test
```

- Chrome öffnet sich sichtbar und klickt sich durch die Szenarien.
- Ohne sichtbares Fenster (wie in der Pipeline): `.\mvnw.cmd test "-Dselenide.headless=true"`
- Nur die Cucumber-Szenarien: `.\mvnw.cmd test "-Dtest=RunCucumberTest"`
- Nur die API-Tests: `.\mvnw.cmd test "-Dtest=RentenApiTest"`

Einzelne Tests lassen sich auch über das Reagenzglas-Symbol (Testing) in VS Code starten.

## Berichte

- `target/cucumber-report.html` – Cucumber-Bericht im Browser öffnen
- `target/surefire-reports/` – JUnit-Ergebnisse
- `target/selenide-reports/` – Screenshot und HTML der Seite, falls ein GUI-Test fehlschlägt
- `target/allure-results/` – Rohdaten für den Allure-Bericht (alle Testarten zusammen)

Allure-Bericht nach den Tests erzeugen:

```powershell
.\mvnw.cmd allure:report    # Bericht bauen: target\site\allure-maven-plugin\index.html per Doppelklick öffnen
.\mvnw.cmd allure:serve     # Bericht bauen und direkt im Browser öffnen
```

Beim ersten Aufruf lädt das Plugin Allure (und Node.js) in den Ordner `.allure/` – das dauert einmalig etwas.
In der Pipeline liegt der fertige Bericht als Artefakt `allure-bericht` am jeweiligen Lauf.

## Anwendung selbst anschauen

```powershell
.\mvnw.cmd spring-boot:run
```

Dann im Browser: http://localhost:8080 – gültige Testnummern: `R-100234`, `R-100567`.
REST: http://localhost:8080/api/renten/R-100234

## Pipeline

`.github/workflows/tests.yml` führt bei jedem Push auf GitHub alle Tests headless aus und legt die Berichte als Artefakt ab.

## Aufbau

```
src/main/java/.../            Anwendung: Controller, Service, Datenmodell
src/main/resources/templates/ Webseiten (Thymeleaf)
src/test/java/.../api/        REST-Tests (ohne Browser)
src/test/java/.../ui/         Selenide-Test mit JUnit 5
src/test/java/.../pages/      Page Objects (Locator und Aktionen je Seite)
src/test/java/.../cucumber/   Cucumber-Runner, Spring-Anbindung, Hooks, Step-Definitions
src/test/resources/features/  Gherkin-Szenarien
```

## Was man hier sieht

- **Selenide:** `$("[data-testid=...]")`, `shouldHave(exactText(...))` wartet automatisch – kein `Thread.sleep`.
- **Stabile Locator:** `data-testid`-Attribute statt XPath.
- **Page Object Pattern:** Die Tests kennen keine Locator, nur Methoden wie `rentennummerAbfragen(...)`.
- **BDD:** `Grundlage` läuft vor jedem Szenario; `Szenariogrundriss` + `Beispiele` = datengetriebener Test.
- **Spring Boot im Test:** `@SpringBootTest` startet die Anwendung, `@Value("${local.server.port}")` holt den Port per Dependency Injection, auch in die Cucumber-Steps (`cucumber-spring`).
- **Versionen:** Spring Boot 3.5.16, Selenide 7.18.0 (Selenium 4.47.0), Cucumber 7.34.3, JUnit 5.14. Spring Boot gibt ältere Selenium- und JUnit-Versionen vor; die `pom.xml` überschreibt sie bewusst.

## Ideen zum Weitermachen

- Weiteres Szenario: „Neue Auskunft“-Link führt zurück zur Startseite
- REST-Test als Cucumber-Szenario schreiben (Steps mit REST Assured)
- Datenbank (H2) statt fester Daten, Testdaten per SQL prüfen
