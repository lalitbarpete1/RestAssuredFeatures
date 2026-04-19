package XMLAPI;

import static io.restassured.RestAssured.*;
import static org.testng.Assert.assertNotNull;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;

public class GetALLUserXmlAPITest {

	@Test
	public void getAllUsersTest() {

		RestAssured.baseURI = "https://gorest.co.in";
		Response response = given().log().all().when().log().all().get("/public/v2/users.xml");
		response.prettyPrint();
// create Response body to String 
		String ResposeBody = response.getBody().asString();

// create xml path object 
		XmlPath xmlPath = new XmlPath(ResposeBody);

// Fetch data from the xmlpath 
		String objectsType = xmlPath.getString("objects.@type");
		System.out.println(objectsType);
		Assert.assertEquals(objectsType, "array");

		System.out.println("-----------------------------------------------------");
		List<String> idType = xmlPath.getList("objects.object.id.@type");
		System.out.println(idType);

		for (String e : idType) {
			System.out.println(e);
			assertNotNull(e);
		}
		System.out.println("----------------------");
		List<Integer> idList = xmlPath.getList("objects.object.id");
		System.out.println(idList);
		List<String> NameList = xmlPath.getList("objects.object.name");
		System.out.println(NameList);
		List<String> emailList = xmlPath.getList("objects.object.email");
		System.out.println(emailList);
		
		for (String e : emailList) {
			System.out.println(e);
			assertNotNull(e);
		}
	}
	
	@Test
	public void HomeWork() 
	{
		// 8 vidio 
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
