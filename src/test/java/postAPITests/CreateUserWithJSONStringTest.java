package postAPITests;

import org.testng.annotations.Test;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class CreateUserWithJSONStringTest {
	
	
	public String getRandonEmail() {
		return "Lalit"+System.currentTimeMillis()+"test@test.com";
	}

	/// public/v2/users
	/// https://gorest.co.in/
	/// 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11
	///

	@Test
	public void createUserwithJSONTEst() {
	RestAssured.baseURI ="https://gorest.co.in";
	String Email = getRandonEmail(); //+ "  \"email\": \"+Email+\",\r\n"  // "+Email+"
	
	given().log().all()
		.header("Authorization","Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
		.contentType(ContentType.JSON)
		.body("{\r\n"
				+ "  \"name\": \"Shivay\",\r\n"
				+ "  \"email\": \""+Email+"\",\r\n"
				+ "  \"gender\": \"male\",\r\n"
				+ "  \"status\": \"active\"\r\n"
				+ "}")
	.when().log().all()
		.post("/public/v2/users")
	.then().log().all()
		.assertThat()
		.statusCode(201);	
	}
	@Test
	public void createUserwithJSONFileTest() {
		RestAssured.baseURI ="https://gorest.co.in";
		given().log().all()
			.header("Authorization","Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
			.contentType(ContentType.JSON)
			.body(new File("./src/resources/jsons/user.json"))
		.when().log().all()
			.post("/public/v2/users")
		.then().log().all()
			.assertThat()
			.statusCode(201);	
		}
	
	@Test
	public void createUserwithJSONFileWtihStringTest() throws IOException {
		RestAssured.baseURI ="https://gorest.co.in";
		
		String Email = getRandonEmail();
		// convert json tpo string 
		String rowjson = new String (Files.readAllBytes(Paths.get("./src/resources/jsons/user.json")));

		String updatejson = rowjson.replace( "{{email}}", Email);
		
		Integer userId =
		given().log().all()
			.header("Authorization","Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
			.contentType(ContentType.JSON)
			.body(updatejson)
		.when().log().all()
			.post("/public/v2/users")
		.then().log().all()
			.assertThat()
			.statusCode(201)
			.extract()
			.path("id");	
		System.out.println(userId);
		}
}