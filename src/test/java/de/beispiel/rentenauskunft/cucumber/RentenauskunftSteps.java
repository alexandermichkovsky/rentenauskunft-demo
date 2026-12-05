package de.beispiel.rentenauskunft.cucumber;

import de.beispiel.rentenauskunft.pages.MeineRenteSeite;
import de.beispiel.rentenauskunft.pages.StartSeite;
import io.cucumber.java.de.Angenommen;
import io.cucumber.java.de.Dann;
import io.cucumber.java.de.Wenn;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;

/**
 * Step-Definitions: Jeder Satz aus der Feature-Datei wird über die Annotation
 * einer Java-Methode zugeordnet. {string} übernimmt den Text in Anführungszeichen als Parameter.
 */
public class RentenauskunftSteps {

    private final StartSeite startSeite = new StartSeite();
    private final MeineRenteSeite meineRente = new MeineRenteSeite();

    @Angenommen("ich bin auf der Startseite der Rentenauskunft")
    public void startseiteOeffnen() {
        startSeite.oeffnen();
    }

    @Wenn("ich die Rentennummer {string} abfrage")
    public void rentennummerAbfragen(String rentennummer) {
        startSeite.rentennummerAbfragen(rentennummer);
    }

    @Dann("sehe ich den Namen {string}")
    public void nameIstSichtbar(String name) {
        meineRente.name().shouldHave(exactText(name));
    }

    @Dann("sehe ich den Auszahlungsbetrag {string}")
    public void betragIstSichtbar(String betrag) {
        meineRente.auszahlungsbetrag().shouldHave(exactText(betrag));
    }

    @Dann("erscheint die Meldung {string}")
    public void meldungIstSichtbar(String meldung) {
        startSeite.meldung().shouldBe(visible).shouldHave(exactText(meldung));
    }
}
