package de.beispiel.rentenauskunft.vergleich.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Page Object für die Startseite – Variante klassisches Selenium. */
public class StartSeite extends BasisSeite {

    // Locator sind nur "Adressen" (By). Gesucht wird erst, wenn eine Methode sie benutzt.
    private final By rentennummerFeld = By.cssSelector("[data-testid=rentennummer]");
    private final By absendenButton = By.cssSelector("[data-testid=absenden]");
    private final By meldung = By.cssSelector("[data-testid=meldung]");

    public StartSeite(WebDriver driver, String baseUrl) {
        super(driver, baseUrl + "/");
    }

    public void rentennummerAbfragen(String rentennummer) {
        var feld = sichtbar(rentennummerFeld);
        feld.clear();                    // Selenium: Feld leeren ist ein eigener Schritt
        feld.sendKeys(rentennummer);
        sichtbar(absendenButton).click();
    }

    public String meldungstext() {
        return sichtbar(meldung).getText();
    }
}
