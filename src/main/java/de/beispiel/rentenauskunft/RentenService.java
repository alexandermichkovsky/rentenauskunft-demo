package de.beispiel.rentenauskunft;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;

/** Fachlogik mit fest hinterlegten, fiktiven Daten (keine Datenbank nötig). */
@Service
public class RentenService {

    /** Gültige Rentennummer: "R-" gefolgt von genau sechs Ziffern, z. B. R-100234. */
    private static final Pattern FORMAT = Pattern.compile("R-\\d{6}");

    private final Map<String, Rente> renten = Map.of(
            "R-100234", new Rente("R-100234", "Erika Mustermann", new BigDecimal("1245.80")),
            "R-100567", new Rente("R-100567", "Max Mustermann", new BigDecimal("987.40"))
    );

    public boolean istGueltigesFormat(String rentennummer) {
        return rentennummer != null && FORMAT.matcher(rentennummer.trim()).matches();
    }

    public Optional<Rente> finde(String rentennummer) {
        return Optional.ofNullable(renten.get(rentennummer.trim()));
    }

    /** Formatiert einen Betrag deutsch, z. B. 1245.80 -> "1.245,80 €" (mit normalem Leerzeichen). */
    public String formatiere(BigDecimal betrag) {
        DecimalFormat format = new DecimalFormat("#,##0.00", DecimalFormatSymbols.getInstance(Locale.GERMANY));
        return format.format(betrag) + " €";
    }
}
