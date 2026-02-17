package postAPITests;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateUser {

	public String getRandonEmail() {
		return "Lalit" + System.currentTimeMillis() + "test@test.com";
	}

	@Test
	public void createUserwithJSONFileWtihStringTest() throws IOException {
		RestAssured.baseURI = "https://gorest.co.in";

		String Email = getRandonEmail();
		// convert json tpo string
		String rowjson = new String(Files.readAllBytes(Paths.get("./src/resources/jsons/user.json")));
		String updatejson = rowjson.replace("{{email}}", Email);

		// 01 Post create a user 
		Integer userId = given().log().all()
				.header("Authorization", "Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
				.contentType(ContentType.JSON).body(updatejson).when().log().all().post("/public/v2/users").then().log()
				.all().assertThat().statusCode(201).extract().path("id");
		System.out.println(userId);
		System.out.println("---------------------------------------------------");
 // 2. user get 
		given().log().all()
				.header("Authorization", "Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
				.when().log().all()
				.get("/public/v2/users/"+userId)
				.then().log().all()
				.assertThat().statusCode(200).and()
				.body("id", equalTo(userId));

	}

}
