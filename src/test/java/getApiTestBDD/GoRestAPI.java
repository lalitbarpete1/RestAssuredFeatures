package getApiTestBDD;
import static io.restassured.RestAssured.*;
//import static org.hamcrest.Matchers.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
public class GoRestAPI {

	@Test
	public void getSingleUser() 
	{
		RestAssured.baseURI= "https://gorest.co.in";
		Response response =
		given()
			.header("Authorization","Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
				.when()
				.get("/public/v2/users/8379848");
		//.then()
			//.statusCode(200);
			//.body("id",equalTo( 8380391));
		
		System.out.println(response.statusCode());
		System.out.println(response.statusLine());
		System.out.println(response.prettyPrint());
	// validate the  json path 
	
		JsonPath js =response.jsonPath();
	    int id =js.getInt("id");
	    System.out.println(id);
	    Assert.assertEquals(id, 8379848);

		String name = js.getString("name");
		Assert.assertEquals(name, "Mukesh Gill");
	    System.out.println(name);
	}
}