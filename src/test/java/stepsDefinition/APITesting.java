package stepsDefinition;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Assert;


import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

public class APITesting {
    @Then("I execute the API to get an access token")
    public void i_execute_the_API_to_get_an_access_token() {
        try{
            RestAssured.baseURI = "https://api-gateway-uat2.dragoncapital.com.vn";
            String strTokenUrl = "/ids/connect/token";
            Response response = given()
                    .header("Content-Type","application/x-www-form-urlencoded")
                    .formParam("client_id", "microservices.investment.orders.api")
                    .formParam("client_secret", "2wvJP~ME7UKJ9C;A9eouF);b")
                    .formParam("grant_type", "client_credentials")
                    .when()
                    .post(strTokenUrl)
                    .then()
                    .extract()
                    .response();

            assertEquals(200, response.statusCode());

            JSONObject jsonObject = new JSONObject(response.getBody().asString());
            String accessToken = jsonObject.get("access_token").toString();
            System.setProperty("access_token", accessToken);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Then("I execute the API to get a list of countries")
    public void iExecuteTheAPIToGetAListOfCountries() {

        try {
            RestAssured.baseURI = System.getProperty("apiUrl");

            String strTokenUrl = "/dragonx/api/Internal/v1/Countries/GetList?SortBy=id&SortDirection=asc";

            Response response = given()
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + System.getProperty("access_token"))
                    .when()
                    .get(strTokenUrl)
                    .then()
                    .extract()
                    .response();

            assertEquals(200, response.statusCode());

            JSONObject jsonObject = new JSONObject(response.getBody().asString());
            JSONArray ja = jsonObject.getJSONArray("items");

            for (int i = 0; i < ja.length(); i++) {
                JSONObject country = ja.getJSONObject(i);
                String countryId = country.get("id").toString();
                String countryName = country.get("name").toString();

                System.out.println("Country ID : " + countryId + " Country Name : " + countryName);
            }

        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

}
