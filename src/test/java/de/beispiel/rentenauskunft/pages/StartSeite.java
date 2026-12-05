package de.beispiel.rentenauskunft.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object für die Startseite.
 * Locator und Aktionen stehen nur hier – die Tests rufen nur sprechende Methoden auf.
 */
public class StartSeite {

    private final SelenideElement rentennummerFeld = $("[data-testid=rentennummer]");
    private final SelenideElement absendenButton = $("[data-testid=absenden]");
    private final SelenideElement meldung = $("[data-testid=meldung]");

    public StartSeite oeffnen() {
        open("/");   // relativ zu Configuration.baseUrl
        return this;
    }

    public void rentennummerAbfragen(String rentennummer) {
        rentennummerFeld.setValue(rentennummer);
        absendenButton.click();
    }

    public SelenideElement meldung() {
        return meldung;
    }
}
