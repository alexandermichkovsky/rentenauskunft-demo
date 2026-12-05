package de.beispiel.rentenauskunft;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * REST-Schnittstelle: GET /api/renten/{rentennummer}
 * 200 = Rente gefunden, 400 = ungültiges Format, 404 = nicht gefunden.
 */
@RestController
@RequestMapping("/api/renten")
public class RentenApiController {

    private final RentenService service;

    public RentenApiController(RentenService service) {
        this.service = service;
    }

    @GetMapping("/{rentennummer}")
    public ResponseEntity<?> rente(@PathVariable String rentennummer) {
        if (!service.istGueltigesFormat(rentennummer)) {
            return ResponseEntity.badRequest().body(Map.of("fehler", "Ungültiges Format"));
        }
        return service.finde(rentennummer)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(404).body(Map.of("fehler", "Rentennummer nicht gefunden")));
    }
}
