package AuthAPI;

import static io.restassured.RestAssured.*;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class OAuth2APITest {
	private String accessToken;


	@BeforeMethod
	public void getAccessToken()
	{
RestAssured.baseURI = "https://test.api.amadeus.com";
		
		Response response = RestAssured.given()
					.contentType(ContentType.URLENC)
					.formParam("grant_type", "client_credentials")
					.formParam("client_id", "3SE4yVkl70LOP1TgsIQBFF5ZJFcUBGAK")
					.formParam("client_secret", "nou7HSYv6A7Wmf9L")
					.when()
						.post("/v1/security/oauth2/token");
					
		Assert.assertEquals(response.getStatusCode(), 200);
		response.prettyPrint();
		accessToken = response.jsonPath().getString("access_token");
		System.out.println("Access Token: "+ accessToken);
		
	}
	
	//if we oauth2 with header, we need to append it with Bearer. 
	@Test
	public void getFlightDetailsTest() {
		RestAssured.given().log().all()
				.header("Authorization", "Bearer " + accessToken)
				.when()
					.get("/v1/shopping/flight-destinations?origin=PAR&maxPrice=200")
					.then().log().all()
						.assertThat()
							.statusCode(200);
				
	}}

