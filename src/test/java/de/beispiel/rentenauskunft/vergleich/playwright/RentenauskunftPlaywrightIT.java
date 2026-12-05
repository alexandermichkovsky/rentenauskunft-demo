package de.beispiel.rentenauskunft.vergleich.playwright;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import de.beispiel.rentenauskunft.vergleich.playwright.pages.MeineRenteSeite;
import de.beispiel.rentenauskunft.vergleich.playwright.pages.StartSeite;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Map;

/**
 * Dieselben GUI-Tests wie mit Selenide/Cucumber – hier mit Playwright.
 * Kein Spring Boot im Test: Die Anwendung muss bereits laufen (Maven startet sie bei "mvn verify").
 */
@TestInstance(TestInstance.Lifecycle.PER_CLASS)   // erlaubt nicht-statische @BeforeAll/@AfterAll
@DisplayName("Rentenauskunft – Playwright")
class RentenauskunftPlaywrightIT {

    private static final String BASE_URL = System.getProperty("baseUrl", "http://localhost:8080");

    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;

    @BeforeAll
    void browserStarten() {
        // Kein eigener Browser-Download: wir nutzen das installierte Chrome (wie Selenium/Selenide)
        playwright = Playwright.create(new Playwright.CreateOptions()
                .setEnv(Map.of("PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD", "1")));
        // Ein Browser für alle Tests – bei Playwright üblich und schneller
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setChannel("chrome")
                .setHeadless(Boolean.getBoolean("headless")));
    }

    @BeforeEach
    void neuerKontext() {
        // Pro Test ein frischer Kontext = wie ein neues Inkognito-Fenster (keine Cookies vom Vortest)
        context = browser.newContext();
        page = context.newPage();
    }

    @AfterEach
    void kontextSchliessen() {
        context.close();
    }

    @AfterAll
    void browserSchliessen() {
        browser.close();
        playwright.close();
    }

    @Test
    @DisplayName("Zeigt Name und Auszahlungsbetrag zu einer gültigen Rentennummer")
    void zeigtAuszahlungsbetragAn() {
        // Arrange
        var startSeite = new StartSeite(page, BASE_URL);
        var meineRente = new MeineRenteSeite(page, BASE_URL);

        // Act
        startSeite.oeffnen();
        startSeite.rentennummerAbfragen("R-100234");

        // Assert – wartet automatisch, bis der Text stimmt
        meineRente.erwarteName("Erika Mustermann");
        meineRente.erwarteAuszahlungsbetrag("1.245,80 €");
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
        var startSeite = new StartSeite(page, BASE_URL);

        // Act
        startSeite.oeffnen();
        startSeite.rentennummerAbfragen(rentennummer);

        // Assert
        startSeite.erwarteMeldung(erwarteteMeldung);
    }
}
