package de.beispiel.rentenauskunft.vergleich.selenium;

import de.beispiel.rentenauskunft.vergleich.selenium.pages.MeineRenteSeite;
import de.beispiel.rentenauskunft.vergleich.selenium.pages.StartSeite;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Dieselben GUI-Tests wie mit Selenide/Cucumber – hier mit klassischem Selenium WebDriver.
 * Kein Spring Boot im Test: Die Anwendung muss bereits laufen (Maven startet sie bei "mvn verify").
 */
@DisplayName("Rentenauskunft – klassisches Selenium")
class RentenauskunftSeleniumIT {

    private static final String BASE_URL = System.getProperty("baseUrl", "http://localhost:8080");

    private WebDriver driver;

    @BeforeEach
    void browserStarten() {
        var optionen = new ChromeOptions();
        if (Boolean.getBoolean("headless")) {
            optionen.addArguments("--headless=new");
        }
        // Den passenden ChromeDriver lädt der Selenium Manager automatisch
        driver = new ChromeDriver(optionen);
    }

    @AfterEach
    void browserSchliessen() {
        driver.quit();   // quit() beendet Browser und Treiber; close() nur das Fenster
    }

    @Test
    @DisplayName("Zeigt Name und Auszahlungsbetrag zu einer gültigen Rentennummer")
    void zeigtAuszahlungsbetragAn() {
        // Arrange
        var startSeite = new StartSeite(driver, BASE_URL);
        var meineRente = new MeineRenteSeite(driver, BASE_URL);

        // Act
        startSeite.oeffnen();
        startSeite.rentennummerAbfragen("R-100234");

        // Assert – Text holen und mit JUnit vergleichen (kein automatisches Wiederholen)
        assertEquals("Erika Mustermann", meineRente.name());
        assertEquals("1.245,80 €", meineRente.auszahlungsbetrag());
    }

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource({
            "ABC,      Ungültiges Format",
            "R-12,     Ungültiges Format",
            "R-000000, Rentennummer nicht gefunden"
    })
    @DisplayName("Zeigt eine Meldung bei ungültiger oder unbekannter Rentennummer")
    void zeigtMeldung(String rentennummer, String erwarteteMeldung) {
        // Arrange
        var startSeite = new StartSeite(driver, BASE_URL);

        // Act
        startSeite.oeffnen();
        startSeite.rentennummerAbfragen(rentennummer);

        // Assert
        assertEquals(erwarteteMeldung, startSeite.meldungstext());
    }
}
