package DesrializationWithJSONArrayRespose;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetAllUsersTest {

	
	@Test
	public void getAllUsersTest()
	{
		RestAssured.baseURI = "https://gorest.co.in";
		Response response = given().log().all()
				.header("Autoraization", "Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
				.when().log().all()
				.get("/public/v2/users");
		
		response.prettyPrint();
	
		// Desirilization JSON -POJO 
		// Step 1 : use Object Maper class from jacsom lib  
		ObjectMapper mapper = new ObjectMapper();
		
		// Read the value and pass to the user class 
		try {
			User[] userres=	mapper.readValue(response.getBody().asString(), User[].class);
			System.out.println(userres);
			for (User user : userres)
			{
				System.out.println("id " +user.getId());
				System.out.println("Name " +user.getName());
				System.out.println("Email" +user.getEmail());
				System.out.println("Gender " +user.getGender());
				System.out.println("Status " +user.getStatus());
			}
			
		} catch (JsonMappingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
		}
	}
}
