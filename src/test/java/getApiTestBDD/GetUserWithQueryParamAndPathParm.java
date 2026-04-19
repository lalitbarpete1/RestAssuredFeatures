package getApiTestBDD;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class GetUserWithQueryParamAndPathParm {

	@Test
	public void GetUserWithQueryParamTest() {
		RestAssured.baseURI = ("https://gorest.co.in/");
		given().log().all()
				.header("Authorization", "Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
				.pathParam("UserID", 7779726)
		.when().log().all().get("/public/v2/users/{UserID}/posts")
				
		.then().log().all()
				.statusCode(200).and()
				.body("title", hasItems("Tutamen absorbeo pariatur harum stillicidium tersus adamo cursus."));

	}

	@DataProvider // based on the data provider each itiration will done 
	public Object[][] getuserData() {
		return new Object[][] { { 8364713, "Aspernatur viduo comburo facere quaerat." },
				{ 7779726, "Tutamen absorbeo pariatur harum stillicidium tersus adamo cursus." },
				{ 7779726, "Tutamen absorbeo pariatur harum stillicidium tersus adamo cursus." }
		};
	}

	@Test (dataProvider ="getuserData")
	public void GetUserWithQueryParamTestData(int userid , String Title) {
		RestAssured.baseURI = ("https://gorest.co.in/");
		given().log().all()
				.header("Authorization", "Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
				.pathParam("UserID", userid)
				
		.when().log().all()
				.get("/public/v2/users/{UserID}/posts")
		.then().log()
				.all().statusCode(200).and()
				.body("title", hasItems(Title));

	}
	@Test()
	public void getUserWithPathParamUsingHashMapTest() {
		
		RestAssured.baseURI = "https://reqres.in";
		
//		//https://reqres.in
//		/api
//		/users
//		?page=2
		
		Map<String, String> pathParamMap = new HashMap<String, String>();
		pathParamMap.put("firstpath", "api");
		pathParamMap.put("secondpath", "users");


		given().log().all()
			.header("Authorization", "Bearer 4c154a79a01fbdb5114f1729760d3c5d907b69ba4e596adf47b976ac881eae11")
			.pathParams(pathParamMap)
			.queryParam("page", 2)
		.when()
			.get("/{firstpath}/{secondpath}")
		.then().log().all()
			.assertThat()
				.statusCode(200);
	}
	
}