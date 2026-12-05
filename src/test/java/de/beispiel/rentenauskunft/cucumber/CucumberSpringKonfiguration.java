package de.beispiel.rentenauskunft.cucumber;

import de.beispiel.rentenauskunft.RentenauskunftApplication;
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Verbindet Cucumber mit Spring Boot: Vor den Szenarien wird die Anwendung
 * auf einem freien Port gestartet. Step-Klassen können dann Spring-Beans
 * und Werte wie den Port per @Autowired / @Value bekommen (Dependency Injection).
 */
@CucumberContextConfiguration
@SpringBootTest(classes = RentenauskunftApplication.class,
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class CucumberSpringKonfiguration {
}
