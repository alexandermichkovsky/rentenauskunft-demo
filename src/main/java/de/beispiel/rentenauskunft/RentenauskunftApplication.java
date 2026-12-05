package de.beispiel.rentenauskunft;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Kleine Beispielanwendung: Eine Webseite und eine REST-Schnittstelle zur Rentenauskunft.
 * Sie dient nur als "System under Test" für die Übungstests.
 */
@SpringBootApplication
public class RentenauskunftApplication {

    public static void main(String[] args) {
        SpringApplication.run(RentenauskunftApplication.class, args);
    }
}
