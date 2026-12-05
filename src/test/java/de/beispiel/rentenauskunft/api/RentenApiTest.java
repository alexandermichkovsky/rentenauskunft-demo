package de.beispiel.rentenauskunft.api;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

/**
 * Non-GUI-Tests: Die REST-Schnittstelle wird direkt aufgerufen, ohne Browser.
 * @SpringBootTest startet die echte Anwendung auf einem freien Port.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class RentenApiTest {

    @Value("${local.server.port}")
    int port;

    @BeforeEach
    void setUp() {
        RestAssured.port = port;
    }

    @Test
    void liefertRenteZuGueltigerNummer() {
        given()
                .when().get("/api/renten/R-100234")
                .then()
                .statusCode(200)
                .body("rentennummer", equalTo("R-100234"))
                .body("name", equalTo("Erika Mustermann"))
                // REST Assured liest JSON-Kommazahlen standardmäßig als float
                .body("monatsbetrag", equalTo(1245.80f));
    }

    @Test
    void liefert404BeiUnbekannterNummer() {
        given()
                .when().get("/api/renten/R-000000")
                .then()
                .statusCode(404)
                .body("fehler", equalTo("Rentennummer nicht gefunden"));
    }

    @Test
    void liefert400BeiUngueltigemFormat() {
        given()
                .when().get("/api/renten/ABC")
                .then()
                .statusCode(400)
                .body("fehler", equalTo("Ungültiges Format"));
    }
}
