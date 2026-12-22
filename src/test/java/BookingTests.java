import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;
import org.testng.Reporter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

public class BookingTests {

    public String lerJson(String caminhoArquivo) throws IOException {
        return new String(Files.readAllBytes(Paths.get(caminhoArquivo)));
    }

    // Define um metodo de teste
    @Test
    public void testGetBooking() {
        // Configura a URL base para as requisições da API
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        // Configura e executa a requisição GET para o endpoint "/booking/"
        given() // Define as configurações da requisição (headers, parâmetros, etc.)
                .header("Accept", "*/*") //adiciona o header accept

                .when() // Indica o início da execução da requisição
                .get("/booking/") // Especifica o endpoint a ser chamado

                .then() // Define as validações da resposta
                .statusCode(200); // Verifica se o status code da resposta é 200 (OK)
    }

    @Test
    public void testGetBookingID() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        given()
                .header("Accept", "application/json")

                .when()
                .get("/booking/595")

                .then()
                .statusCode(200)
                .body("firstname", equalTo("Josh"))
                .body("lastname", equalTo("Allen"))
                .body("totalprice", equalTo(111))
                .body("depositpaid", is(true))
                .body("bookingdates.checkin", equalTo("2018-01-01"))
                .body("bookingdates.checkout", equalTo("2019-01-01"))
                .body("additionalneeds", equalTo("super bowls"))
                .log().all();

    }

    @Test
    public void testCreateBooking() throws IOException {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
        String jsonBody = lerJson("src/test/resources/payloads/reserva.json");

        given()
                .header("Content-Type", "application/json")
                .body(jsonBody)

                .when()
                .post("/booking")

                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/booking-schema.json"));

        Reporter.log("[PASS] Status Code: 200 OK", true);
        Reporter.log("[PASS] Contrato JSON validado com sucesso!", true);

    }
}
