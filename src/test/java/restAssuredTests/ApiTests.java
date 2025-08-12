package restAssuredTests;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;

public class ApiTests {

    @Test
    public void verifyWeatherForMarsaAlam() {

            Response weatherResponse = given()
                    .queryParam("access_key", "aa08bbc3aed4e8b6eb1aab15cce5bb5b")
                    .queryParam("query", "Marsa Alam")
                    .when()
                    .get("http://api.weatherstack.com/current");

            weatherResponse.then()
                    .statusCode(200)
                    .body("location.name", equalTo("Marsa Alam"));

            String weatherDescription = weatherResponse.jsonPath().getString("current.weather_descriptions[0]");
            System.out.println("✅ API Verification: Weather in Marsa Alam is: " + weatherDescription);


    }
    @Test
    public void verifyRestaurantsInMarsaAlam() {
        double lat = 25.0744;
        double lon = 34.8916;
        Response placesResponse = given()
                .queryParam("categories", "restaurant")
                .queryParam("bias", String.format("proximity:%.4f,%.4f", lon, lat))
                .queryParam("limit", 5)
                .queryParam("apiKey", "2a7bcbb722ac4aa7841b547545175abf")
                .when()
                .get("https://api.geoapify.com/v2/places");

        placesResponse.then()
                .statusCode(200)
                .body("features.size()", greaterThan(0));

        String firstRestaurantName = placesResponse.jsonPath().getString("features[0].properties.name");
        System.out.println("✅ API Verification: Found nearby restaurant: " + firstRestaurantName);
    }
    public void verifyFlightOptionsFromCairoToMarsaAlam() {
        Response flightResponse = given()
                .queryParam("access_key","86c14df7e598eac1940a3de42a6ffbf1")
                .queryParam("dep_iata", "CAI")
                .queryParam("arr_iata", "RMF")
                .queryParam("limit", 1)
                .when()
                .get("http://api.aviationstack.com/v1/flights"); // Note: Free plan uses HTTP

        flightResponse.then()
                .statusCode(200)
                .body("data.size()", greaterThan(0))
                .body("data[0].departure.iata", equalTo("CAI"))
                .body("data[0].arrival.iata", equalTo("RMF"));

        String flightStatus = flightResponse.jsonPath().getString("data[0].flight_status");
        System.out.println("✅ API Verification: Found a flight from CAI to RMF. Status: " + flightStatus);
        System.out.println("--------------------------------------------------");
    }

    }
