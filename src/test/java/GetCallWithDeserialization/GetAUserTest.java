package GetCallWithDeserialization;

import static io.restassured.RestAssured.*;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetAUserTest {

	@Test
	public void getSingleUserTest() throws Exception {
		RestAssured.baseURI = "https://gorest.co.in";

		Response response = given().log().all()
				.header("Autoraization", "Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
				.when().log().all().get("/public/v2/users/8370595");
		response.prettyPrint();

		// Deserilazation
		//
		ObjectMapper mapper = new ObjectMapper();
		try {
		User userRes= mapper.readValue(response.getBody().asString(), User.class);
		//User userRes =mapper.readValue(response.getBody().asString(), User.class);
		System.out.println(userRes);
		Assert.assertEquals(userRes.getName(), "Kalyani Dubashi");
		Assert.assertEquals(userRes.getId(), 8370595);
		Assert.assertEquals(userRes.getGender(), "male");
		Assert.assertEquals(userRes.getEmail(), "kalyani_dubashi@robel.test");
		
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
		}
	@Test
	public void getSingleUserLombkTest() throws Exception {
		RestAssured.baseURI = "https://gorest.co.in";

		Response response = given().log().all()
				.header("Autoraization", "Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
				.when().log().all().get("/public/v2/users/8370595");
		response.prettyPrint();

		// Deserilazation
		//
		ObjectMapper mapper = new ObjectMapper();
		try {
			UserLombok userRes= mapper.readValue(response.getBody().asString(), UserLombok.class);
			// serlization object ref of lomok class 
		//User userRes =mapper.readValue(response.getBody().asString(), User.class);
		System.out.println(userRes);
		Assert.assertEquals(userRes.getName(), "Kalyani Dubashi");
		Assert.assertEquals(userRes.getId(), 8370595);
		Assert.assertEquals(userRes.getGender(), "male");
		Assert.assertEquals(userRes.getEmail(), "kalyani_dubashi@robel.test");
		
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
		}
	}
