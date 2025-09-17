package Four;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONArray;
import org.json.JSONObject;
public class ParsingJsonResponseData {

	//@Test
	void testJsonResponse() 
	{
		//approah 1
		/*given()
			.contentType("ContenType.JSON")
		.when()
			.get("http://localhost:3000/people")
		.then()
			.statusCode(200)
			.body("x.people[2].number",equalTo("456754675"));
			
	}*/
		//approach 2
		Response res=given()
				.contentType("ContentType.JSON")
		.when()
			.get("http://localhost:3000/people");
		Assert.assertEquals(res.getStatusCode(), 200); //validation1
		Assert.assertEquals(res.header("Content-Type"), "application/json");
		String number=res.jsonPath().get("x.people[2].number").toString();
		Assert.assertEquals(number, "456754675");
	
	}
	@Test
	void testJsonResponseBodydat() 
	{
		
		//approach 2
		Response res=given()
				.contentType(ContentType.JSON)
		.when()
			.get("http://localhost:3000/people");
		/*Assert.assertEquals(res.getStatusCode(), 200); //validation1
		Assert.assertEquals(res.header("Content-Type"), "application/json");
		String number=res.jsonPath().get("x.people[2].number").toString();
		Assert.assertEquals(number, "456754675");*/
		
		JSONObject jo=new JSONObject(res.asString());
		//JSONArray peopleArray = new JSONArray(res.asString());
		for(int i=0;i<jo.getJSONArray("people").length();i++)
		{
		//	String number=jo.getJSONArray("people").
			//		getJSONObject(i).get("number").toString();
			 String number = jo.getJSONArray("people").getJSONObject(i).get("number").toString();
			System.out.println(number);
		}
		
		//search 
		boolean status=false;
		for(int i=0;i<jo.getJSONArray("people").length();i++)
		{
		//	String number=jo.getJSONArray("people").
			//		getJSONObject(i).get("number").toString();
			 String number = jo.getJSONArray("people").getJSONObject(i).get("number").toString();
			System.out.println(number);
			if(number.equals("8996996"))
			{
				status=true;
				break;
			}
		}
		
		
	
	}

	
}
