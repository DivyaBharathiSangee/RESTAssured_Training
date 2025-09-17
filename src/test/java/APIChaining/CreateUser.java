package APIChaining;
//import net.minidev.json.JSONObject;
import static io.restassured.RestAssured.given;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;
public class CreateUser {

	@Test
	void test_createUser(ITestContext context)
	{
		Faker faker=new Faker(); //way to create request body
		JSONObject data=new JSONObject();
		data.put("name", faker.name().fullName());
		data.put("gender","Male");
		data.put("email", faker.internet().emailAddress());
		data.put("status", "inactive");
		String bearerToken="9a1b6706cfc2f6180c35a03a23d23dd172425d7f16aaed84eddb98c185ace6d2";
		int id=given()
			.headers("Authorization","Bearer "+bearerToken)
			.contentType("application/json")
			.body(data.toString())
		.when()
			.post("https://gorest.co.in/public/v2/users")
			.jsonPath().getInt("id");
		System.out.println("Generated id"+id);
		context.setAttribute("user_id", id)	; //test level 
		context.getSuite().setAttribute("user_id",id); //suitelevel
	}
}
