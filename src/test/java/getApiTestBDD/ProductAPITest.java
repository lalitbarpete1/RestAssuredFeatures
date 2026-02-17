package getApiTestBDD;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;
import java.util.List;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class ProductAPITest {

	@Test
	public void gerProductAPITest() {
		RestAssured.baseURI = "https://fakestoreapi.com";
		Response res =
		given()
			.when()
				.get("/products");
		System.out.println(res.statusCode());
		System.out.println(res.statusLine());
		System.out.println(res.prettyPrint());
		JsonPath js = res.jsonPath();
		List<Integer> ids =js.getList("id");
		System.out.println(ids);
		List<Double> priceList =js.getList("price");
		System.out.println(priceList);
		
		List<Double> rateList =js.getList("rating.rate");
		System.out.println(rateList);
		
		List <Integer> countList = js.getList("rating.count");
		System.out.println(countList);
		
		for (int i=0;i<ids.size(); i++)
		{
			int id = ids.get(i);
			Object price  = priceList.get(i);
			Object  rate  = rateList.get(i);  // we have used object to avoid the type casting 
			int count  = countList.get(i);
		System.out.println("ID :" + id  + " Price :" + price + " Rate : " +rate + " Cout  : " + count );
		}
	}
	
	@Test
	public void gerProductCountTest() {
		RestAssured.baseURI = "https://fakestoreapi.com";
				given()
					.when()
						.get("/products")
							.then().log().all()
							.statusCode(200)
								.and()
									.body("$.size()",equalTo(20));
		

	}
}
