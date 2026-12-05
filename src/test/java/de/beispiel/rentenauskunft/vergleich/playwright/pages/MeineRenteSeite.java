package de.beispiel.rentenauskunft.vergleich.playwright.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** Page Object für die Ergebnisseite "Meine Rente" – Variante Playwright. */
public class MeineRenteSeite extends BasisSeite {

    private final Locator name;
    private final Locator auszahlungsbetrag;

    public MeineRenteSeite(Page page, String baseUrl) {
        super(page, baseUrl + "/rente");
        // getByTestId sucht standardmäßig das Attribut data-testid
        this.name = page.getByTestId("name");
        this.auszahlungsbetrag = page.getByTestId("auszahlungsbetrag");
    }

    public void erwarteName(String text) {
        assertThat(name).hasText(text);
    }

    public void erwarteAuszahlungsbetrag(String text) {
        assertThat(auszahlungsbetrag).hasText(text);
    }
}
