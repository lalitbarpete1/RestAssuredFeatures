package getApiTestBDD;

import  static io.restassured.RestAssured.*;  
import static org.hamcrest.Matchers.*; 
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class contactsApiGet {
	
	@BeforeMethod 
	public void setup()
	{
		RestAssured.baseURI="https://thinking-tester-contact-list.herokuapp.com";
		
	}
	@Test (priority =1)
	public void getcontactAPITest() {
		given().log().all()
			.header("authorization", "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OTg4YTNkMjMxODRjZTAwMTUwOTZiYTQiLCJpYXQiOjE3NzA1NjUyMTJ9.p9Vl-aKzihZJ9CR1iGXI0R-T2HcMVb65AHXSaLGMHM8")
			.when()
				.get("/contacts")
					.then().log().all()
						.assertThat()
							.statusCode(200)
								.and()
									.contentType(ContentType.JSON);
	}
	@Test (priority =2)
	public void getcontactAPITestError() {
		given().log().all()
			.header("authorization", "Bearer -Lalit")
			.when()
				.get("/contacts")
					.then().log().all()
						.assertThat()
							.statusCode(401)
							.and()
								.body("error", equalTo("Please authenticate."));
	}
	@Test (priority =3)
	public void getcontactAPITestTokenError() {
		
		String errorMessg =
		given().log().all()
			.header("authorization", "Bearer -Lalit")
			.when()
				.get("/contacts")
					.then()
					.extract()
					.path("error");
		System.out.println(errorMessg);
	}
	
}