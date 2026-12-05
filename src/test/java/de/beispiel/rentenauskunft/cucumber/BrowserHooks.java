package de.beispiel.rentenauskunft.cucumber;

import com.codeborne.selenide.Configuration;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.springframework.beans.factory.annotation.Value;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/** Vor jedem Szenario: Selenide auf die gestartete Anwendung zeigen lassen. Danach: Browser schließen. */
public class BrowserHooks {

    @Value("${local.server.port}")
    int port;

    @Before
    public void browserVorbereiten() {
        Configuration.baseUrl = "http://localhost:" + port;
        Configuration.reportsFolder = "target/selenide-reports";
        // Sichtbarer Browser lokal; in der Pipeline: mvn test -Dselenide.headless=true
    }

    @After
    public void browserSchliessen() {
        closeWebDriver();
    }
}
