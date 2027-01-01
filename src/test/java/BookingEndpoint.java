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

    public void getBookingsId(int bookingId) {

        given()
                .header("Accept", "application/json")
                .when()
                .get(BASE_URL + "/booking/{id}", bookingId)
                .then()
                .log().all()
                .statusCode(200)
                .body("firstname", equalTo("Mark"))
                .body("lastname", equalTo("Smith"))
                .body("totalprice", equalTo(600))
                .body("depositpaid", is(false))
                .body("bookingdates.checkin", equalTo("2026-01-01"))
                .body("bookingdates.checkout", equalTo("2026-01-02"))
                .body("additionalneeds", equalTo("Breakfast"));
    }

    public int createBookings() throws IOException {
        RestAssured.baseURI = BASE_URL;

        String jsonBody = lerJson("src/test/resources/payloads/reserva.json");

        int bookingId = given()
                .header("Content-Type", "application/json")
                .body(jsonBody)
                .when()
                .post("/booking")
                .then()
                .log().all()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/booking-schema.json"))
                .extract()
                .path("bookingid");

        return bookingId;

    }

    public void updateBooking(int bookingId, String token) throws IOException {

        String jsonBody = lerJson("src/test/resources/payloads/atualizacao_completa.json");

        given()
                .contentType("application/json")
                .accept("application/json")
                .cookie("token", token)
                .body(jsonBody)
                .when()
                .put(BASE_URL + "/booking/{id}", bookingId)
                .then()
                .log().all()
                .statusCode(200)
                .body("firstname", equalTo("Ricardo"))
                .body("lastname", equalTo("Atualizacao"))
                .body("totalprice", equalTo(498))
                .body("depositpaid", is(true))
                .body("bookingdates.checkin", equalTo("2026-12-23"))
                .body("bookingdates.checkout", equalTo("2026-12-26"))
                .body("additionalneeds", equalTo("Dinner"));

    }

    public void partialUpdateBooking(int bookingId, String token) {

        String jsonBody = "{\"firstname\":\"Eduardo\",\"lastname\":\"Oliver\"}";

        given()
                .contentType("application/json")
                .accept("application/json")
                .cookie("token", token)
                .body(jsonBody)
                .when()
                .patch(BASE_URL + "/booking/{id}", bookingId)
                .then()
                .statusCode(200)
                .body("firstname", equalTo("Eduardo"))
                .body("lastname", equalTo("Oliver"))
                .body("totalprice", equalTo(600))
                .body("depositpaid", is(false));
    }

    public void deleteBooking (int bookingId, String token){
        given()
                .cookie("token", token)
                .when()
                .delete(BASE_URL + "/booking/{id}", bookingId)
                .then()
                .statusCode(201);
    }

}
