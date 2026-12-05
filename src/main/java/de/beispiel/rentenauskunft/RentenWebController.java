package de.beispiel.rentenauskunft;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

/** Webseiten: Startseite mit Eingabefeld und Ergebnisseite "Meine Rente". */
@Controller
public class RentenWebController {

    private final RentenService service;

    public RentenWebController(RentenService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String startseite() {
        return "index";
    }

    @GetMapping("/rente")
    public String rente(@RequestParam(name = "nummer", defaultValue = "") String nummer, Model model) {
        model.addAttribute("nummer", nummer);

        if (!service.istGueltigesFormat(nummer)) {
            model.addAttribute("meldung", "Ungültiges Format");
            return "index";
        }

        Optional<Rente> rente = service.finde(nummer);
        if (rente.isEmpty()) {
            model.addAttribute("meldung", "Rentennummer nicht gefunden");
            return "index";
        }

        model.addAttribute("rente", rente.get());
        model.addAttribute("betrag", service.formatiere(rente.get().monatsbetrag()));
        return "rente";
    }
}
