package PostAPIWithDiffrentBody;
import static io.restassured.RestAssured.*;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class PostApiDiffrentFormat {

	@Test
	public void bodyWithText() {

		RestAssured.baseURI = "https://postman-echo.com";
		String payload = "Hi this Lalit";
		given().log().all()
			.contentType(ContentType.TEXT)
			.body(payload)
		.when().log().all()
			.post("/post")
		.then().log().all()
			.assertThat().statusCode(200);
		
	}
	
	@Test
	public void bodyWithJavaScript() {

		RestAssured.baseURI = "https://postman-echo.com";
		String payload = "<script>\r\n"
				+ "function myFunction() {\r\n"
				+ "  document.getElementById(\"demo\").innerHTML = \"Paragraph changed.\";\r\n"
				+ "}\r\n"
				+ "</script>";
		given().log().all()
			.contentType("application/javascript;charset =utf-8") //application/javascript
			.body(payload)
		.when().log().all()
			.post("/post")
		.then().log().all()
			.assertThat().statusCode(200);
	}
	@Test
	public void bodyWithHTML() {

		RestAssured.baseURI = "https://postman-echo.com";
		String payload = "<html>\r\n"
				+ "<head>\r\n"
				+ "<title>Page Title</title>\r\n"
				+ "</head>\r\n"
				+ "<body>\r\n"
				+ "\r\n"
				+ "<h1>This is a Heading</h1>\r\n"
				+ "<p>This is a paragraph.</p>\r\n"
				+ "\r\n"
				+ "</body>\r\n"
				+ "<p0p/html>";
		given().log().all()
			.contentType(ContentType.HTML)  // text/html
			.body(payload)
		.when().log().all()
			.post("/post")
		.then().log().all()
			.assertThat().statusCode(200);
	}
	@Test
	public void bodyWithXML() {

		RestAssured.baseURI = "https://postman-echo.com";
		String payload = "<dependency>\r\n"
				+ "			<groupId>io.rest-assured</groupId>\r\n"
				+ "			<artifactId>rest-assured</artifactId>\r\n"
				+ "			<version>6.0.0</version>\r\n"
				+ "		</dependency>";
		given().log().all()
			.contentType("application/xml;charset=utf-8")  //  ContentType.XML data is blank ? add car set 
			.body(payload)
		.when().log().all()
			.post("/post")
		.then().log().all()
			.assertThat().statusCode(200);
	}
	// multipart forum data
	// how to you attached the file in rest assured 
	@Test
	public void bodyWithMultyPart() {

		RestAssured.baseURI = "https://postman-echo.com";
		given().log().all()
			.contentType(ContentType.MULTIPART)
			.multiPart("resume", new File("C:\\Users\\Lalit\\Documents\\a.pdf"))
			.multiPart("name", "ngf")
	.when()
		.post("/post")
	.then().log().all()
		.assertThat().statusCode(200);
	
	}
	@Test
	public void bodyWithPDF() {

		RestAssured.baseURI = "https://postman-echo.com";
		given().log().all()
			.contentType("apllication/pdf")
			.body( new File("C:\\Users\\Lalit\\Documents\\a.pdf"))
	.when()
		.post("/post")
	.then().log().all()
		.assertThat().statusCode(200);
	
	}	
	
	@Test
	public void bodyWithImage() {

		RestAssured.baseURI = "https://postman-echo.com";
		given().log().all()
			.contentType("image/png")
			.body( new File("C:\\Users\\Lalit\\Pictures\\01.png"))
	.when()
		.post("/post")
	.then().log().all()
		.assertThat().statusCode(200);
	
	}
}
