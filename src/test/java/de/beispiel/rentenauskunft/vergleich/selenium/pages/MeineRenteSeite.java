package de.beispiel.rentenauskunft.vergleich.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Page Object für die Ergebnisseite "Meine Rente" – Variante klassisches Selenium. */
public class MeineRenteSeite extends BasisSeite {

    private final By name = By.cssSelector("[data-testid=name]");
    private final By auszahlungsbetrag = By.cssSelector("[data-testid=auszahlungsbetrag]");

    public MeineRenteSeite(WebDriver driver, String baseUrl) {
        super(driver, baseUrl + "/rente");
    }

    public String name() {
        return sichtbar(name).getText();
    }

    public String auszahlungsbetrag() {
        return sichtbar(auszahlungsbetrag).getText();
    }
}
