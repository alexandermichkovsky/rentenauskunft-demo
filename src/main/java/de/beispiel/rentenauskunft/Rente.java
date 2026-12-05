package de.beispiel.rentenauskunft;

import java.math.BigDecimal;

/** Eine Rente mit Rentennummer, Name und monatlichem Auszahlungsbetrag (fiktive Testdaten). */
public record Rente(String rentennummer, String name, BigDecimal monatsbetrag) {
}
