package Six;
import java.io.File;
import io.restassured.response.Response;
import io.restassured.module.jsv.JsonSchemaValidator;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
public class JSONSchemaValidation {

	@Test
	void jsonschemaValidations()
	{
		given()
		
		.when()
			.get("http://localhost:3000/people")
		.then()
			.assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("peopleschema.json"));
	}
}
