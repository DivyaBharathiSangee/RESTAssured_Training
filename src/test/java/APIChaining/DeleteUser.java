package APIChaining;
//import net.minidev.json.JSONObject;
import static io.restassured.RestAssured.given;

import org.testng.ITestContext;
import org.testng.annotations.Test;
public class DeleteUser {

	@Test
	void test_deleteUser(ITestContext context)
	{
		String bearerToken="9a1b6706cfc2f6180c35a03a23d23dd172425d7f16aaed84eddb98c185ace6d2";
		int id=(Integer)context.getAttribute("user_id");
		given()
			.headers("Authoriazation","Bearer "+bearerToken)
			.pathParam("id",id)
		.when()
			.delete("https://gorest.co.in/public/v2/users/{id}")
		.then()
			.statusCode(204)
			.log().all();
		
	}
}
