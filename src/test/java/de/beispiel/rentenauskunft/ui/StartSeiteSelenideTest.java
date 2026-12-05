package de.beispiel.rentenauskunft.ui;

import com.codeborne.selenide.Configuration;
import de.beispiel.rentenauskunft.pages.MeineRenteSeite;
import de.beispiel.rentenauskunft.pages.StartSeite;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.closeWebDriver;

/**
 * GUI-Test mit Selenide und JUnit 5 – ohne Cucumber.
 * Zum Vergleich mit den Cucumber-Szenarien unter src/test/resources/features.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class StartSeiteSelenideTest {

    @Value("${local.server.port}")
    int port;

    private final StartSeite startSeite = new StartSeite();
    private final MeineRenteSeite meineRente = new MeineRenteSeite();

    @BeforeEach
    void setUp() {
        Configuration.baseUrl = "http://localhost:" + port;
        Configuration.reportsFolder = "target/selenide-reports";
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    @Test
    void zeigtAuszahlungsbetragAn() {
        startSeite.oeffnen().rentennummerAbfragen("R-100234");

        // shouldHave/shouldBe warten automatisch (Standard: bis zu 4 Sekunden)
        meineRente.name().shouldHave(exactText("Erika Mustermann"));
        meineRente.auszahlungsbetrag().shouldHave(exactText("1.245,80 €"));
    }

    @Test
    void zeigtMeldungBeiUngueltigemFormat() {
        startSeite.oeffnen().rentennummerAbfragen("ABC");

        startSeite.meldung().shouldBe(visible).shouldHave(exactText("Ungültiges Format"));
    }
}
