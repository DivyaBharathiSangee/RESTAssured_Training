package Authendication;
import java.io.File;
import io.restassured.response.Response;
import io.restassured.module.jsv.JsonSchemaValidator;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
public class Authendications {

	//@Test
	void testBasicAuthendication()
	{
		given()
			.auth().basic("postman", "password")
		.when()
			.get("https://postman-echo.com/basic-auth")
		.then()
			.statusCode(200);
			//.body("authendicated", equalTo(true));
	}
	//@Test
	void testDigestAuthendication()
	{
		given()
			.auth().digest("postman", "password")
		.when()
			.get("https://postman-echo.com/basic-auth")
		.then()
			.statusCode(200);
			//.body("authendicated", equalTo(true));
	}
	//@Test
	void PreemptiveAuthendication()
	{
		given()
			.auth().preemptive().basic("postman", "password")
		.when()
			.get("https://postman-echo.com/basic-auth")
		.then()
			.statusCode(200);
			//.body("authendicated", equalTo(true));
	}
	//@Test
	/*void BearerTokenAuthendication()
	{
		
		String bearer="_pat_11APLNEXA0y9cnSxYiC0sy_j56j1IuXLL5dV3S82vmoUA4SvvDqf0r9kne16el2f7RGTCQPTTKF3Q9pY8I";
		given()
			.headers("Authorization","Bearer"+bearer)
		.when()
			.get("https://api.github.com/user/repos")
		.then()
			.statusCode(200);
		//.body("authendicated", equalTo(true));
	}*/
	@Test
	void OAuth1Authendication()
	{
		
		
		given()
			.auth().oauth("consumerKey","consumerSecrat","accessToken","tokenSecrate")
			
		.when()
			.get("https://api.github.com/user/repos")
		.then()
			.statusCode(200);
		//.body("authendicated", equalTo(true));
	}
	@Test
	void APIKeyAuthendication()
	{
		
		
		given()
			.queryParam("apiid", "") //apiid is api key 
			
		.when()
			.get("url")
		.then()
			.statusCode(200);
		//.body("authendicated", equalTo(true));
	}
	
	
}
