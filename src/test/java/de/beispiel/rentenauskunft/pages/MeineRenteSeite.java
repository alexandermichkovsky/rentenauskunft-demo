package de.beispiel.rentenauskunft.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

/** Page Object für die Ergebnisseite "Meine Rente". */
public class MeineRenteSeite {

    public SelenideElement name() {
        return $("[data-testid=name]");
    }

    public SelenideElement auszahlungsbetrag() {
        return $("[data-testid=auszahlungsbetrag]");
    }
}
