import io.restassured.RestAssured;
import org.testng.Reporter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

public class BookingEndpoint {

    private final String BASE_URL = "https://restful-booker.herokuapp.com";

    public String lerJson(String caminhoArquivo) throws IOException {
        return new String(Files.readAllBytes(Paths.get(caminhoArquivo)));
    }

    public String getToken() {
        return given()
                .contentType("application/json")
                .body("{\"username\":\"admin\",\"password\":\"password123\"}")
                .when()
                .post(BASE_URL + "/auth")
                .then()
                .statusCode(200)
                .extract()
                .path("token");
    }

    public void getAllBookings() {
        RestAssured.baseURI = BASE_URL;

        given()
                .header("Accept", "*/*")
                .when()
                .get("/booking/")
                .then()
                .statusCode(200);
    }

    public void getBookingsId() {
        RestAssured.baseURI = BASE_URL;

        given()
                .header("Accept", "application/json")
                .when()
                .get("/booking/595")
                .then()
                .statusCode(200)
                .body("firstname", equalTo("John"))
                .body("lastname", equalTo("Smith"))
                .body("totalprice", equalTo(111))
                .body("depositpaid", is(true))
                .body("bookingdates.checkin", equalTo("2018-01-01"))
                .body("bookingdates.checkout", equalTo("2019-01-01"))
                .body("additionalneeds", equalTo("Breakfast"));
    }

    public void createBookings() throws IOException {
        RestAssured.baseURI = BASE_URL;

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
