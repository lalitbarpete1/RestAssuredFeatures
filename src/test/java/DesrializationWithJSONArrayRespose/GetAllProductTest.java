package DesrializationWithJSONArrayRespose;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetAllProductTest {

	@Test
	public void getAllProduct() {
		RestAssured.baseURI = "https://fakestoreapi.com";
		Response response = 
				given().log().all()
				.when().log().all().
					get("/products");

		response.prettyPrint();

		// Desirilization JSON -POJO
		// Step 1 : use Object Maper class from jacsom lib
		ObjectMapper mapper = new ObjectMapper();
		try {
			Product[]  product =mapper.readValue(response.getBody().asString(), Product[].class);
			for (Product p :product )
			{
				System.out.println("Id " +p.getId());
				System.out.println("Title " +p.getTitle());
				System.out.println("Price " +p.getPrice());
				System.out.println("Description" +p.getDescription());
				System.out.println("Image" +p.getImage());
		
				System.out.println("Rate" +p.getRating().getRate());
				System.out.println("count" +p.getRating().getCount());
				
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
