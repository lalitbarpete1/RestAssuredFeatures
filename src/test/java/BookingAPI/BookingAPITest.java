package BookingAPI;

import org.testng.annotations.BeforeGroups;

import io.restassured.RestAssured;

public class BookingAPITest {
	
	@BeforeGroups
	public void getToken() {
		RestAssured.baseURI = "https://restful-booker.herokuapp.com";
		
		
		
	}

}
