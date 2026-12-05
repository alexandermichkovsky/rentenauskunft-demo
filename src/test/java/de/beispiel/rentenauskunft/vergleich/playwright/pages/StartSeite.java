package de.beispiel.rentenauskunft.vergleich.playwright.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** Page Object für die Startseite – Variante Playwright. */
public class StartSeite extends BasisSeite {

    // Playwright bevorzugt Locator, wie ein Mensch die Seite sieht: Beschriftung, Rolle, Text.
    // Wie bei Selenide wird erst gesucht, wenn mit dem Locator etwas passiert (lazy).
    private final Locator rentennummerFeld;
    private final Locator absendenButton;
    private final Locator meldung;

    public StartSeite(Page page, String baseUrl) {
        super(page, baseUrl + "/");
        this.rentennummerFeld = page.getByLabel("Rentennummer");
        this.absendenButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Auskunft anzeigen"));
        this.meldung = page.getByTestId("meldung");
    }

    public void rentennummerAbfragen(String rentennummer) {
        rentennummerFeld.fill(rentennummer);   // fill() leert das Feld vorher selbst
        absendenButton.click();                // click() wartet, bis der Button klickbar ist
    }

    // Prüfmethode: assertThat(...) wartet und wiederholt, bis der Text passt (Standard: 5 s)
    public void erwarteMeldung(String text) {
        assertThat(meldung).hasText(text);
    }
}
