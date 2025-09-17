package Authendication;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.http.ContentType.*;
import io.restassured.response.Response;
public class SampleRestAssured {

	@Test
	public void auth()
	{
		Response res=
				(Response) given()
			.baseUri("")
			.contentType("")
			
			.when()
				.get("")
			.then()
				.statusCode(200);
	}

	
}
