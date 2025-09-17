package APIChaining;


//import net.minidev.json.JSONObject;

import static io.restassured.RestAssured.*;

import org.testng.ITestContext;

public class GetUser {

	
	void test_getUser(ITestContext context)
	{
		int id=(Integer)context.getAttribute("user_id"); //should come from create user 
	
		String bearerToken="9a1b6706cfc2f6180c35a03a23d23dd172425d7f16aaed84eddb98c185ace6d2";
		given()
			.headers("authorization","Bearer "+bearerToken)
			.pathParam("id", id)
		.when()
			.get("https://gorest.co.in/public/v2/users/{id}")
		.then()
			.statusCode(200)
			.log().all();
	}
}
