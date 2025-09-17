package Five;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.List;
public class ParsingXMLResponse {

	@Test
	void textXMLResponse() 
	{
		//approach 1
		given()
		.when()
			.get("http://restapi.adequateshop.com/api/Traveler?page=1")
		.then()
			.statusCode(200)
			.body("Travelinfo.page", equalTo("1"))
			//xpath 
			.body("TravelInfo.traverlers.TraverInfo[0].name", equalTo("bharathy"));
		//return response in a variable
		
		Response res=given()
				.when()
					.get("");
		Assert.assertEquals(res.getStatusCode(), 200);
		Assert.assertEquals(res.header("Content-Type"),"application/xml");
		String pageno=res.xmlPath().get("TraverInfo.page").toString();	
		Assert.assertEquals(pageno, "1");
			
		}
	@Test
	void testResponseBody()
	{
		Response res=given()
		.when()
			.get("http://restapi.adequateshop.com/api/Traveler?page=1");
		XmlPath xmlobj=new XmlPath(res.asString()); //to convert entire response to string format 
		//all traverls info 			
		List<String> traverllers=xmlobj.getList("TraverlInfo.parentnode.traverlinformation");
		Assert.assertEquals(traverllers.size(), 10);
		
		//verify travellername present in response
		boolean status=false;
		List<String> traverllerNames=xmlobj.getList("TraverlInfo.parentnode.traverlinformation.name");
		for(String travellername:traverllerNames)
		{
			System.out.println(travellername);
			if(travellername.equals("bharathy"))
			{
				status=true;
				break;
			}
		}
		Assert.assertEquals(status, true);
		
	}
}
