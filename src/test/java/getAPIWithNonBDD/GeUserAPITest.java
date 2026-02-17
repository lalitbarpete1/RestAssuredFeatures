package getAPIWithNonBDD;

import java.util.List;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

// 1. we use the non static import for the rest assured 
public class GeUserAPITest {

	@Test
	public void getContactsTest() {

		RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com";
		// 2. set the rest assure base URI
		RequestSpecification reqest = RestAssured.given();
		// 3. create a variable to for the RequestSpecification to hold the given value
		reqest.header("authorization",
				"Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OTg4YTNkMjMxODRjZTAwMTUwOTZiYTQiLCJpYXQiOjE3NzA5NTg3MzR9.owgVgZ3w_N3Q2KCeDkOmc2BYkmzB-fUua4F21ahXOjI");
		// 3. Header is given to req

		Response response = reqest.get("/contacts");
		// 4. called the get API and stored in local variable as Response for Response
		// interface

		System.out.println(response.statusCode());
		System.out.println(response.statusLine());
		response.prettyPrint();

		String contentType = response.header("content-type");
		System.out.println(contentType);
		Headers headers = response.headers();
		List<Header> HeaderList = headers.asList();
		System.out.println(HeaderList.size());

		for (Header e : HeaderList) {

			String name = e.getName();
			String value = e.getValue();
			
			System.out.println(name + " : " + value);
		}
		// advantages  -> debug is easy 
		// fetch and send to data to other function s
		// complex line by line go with 
		// log is available on given only in non BDD frame work 
	}
}
