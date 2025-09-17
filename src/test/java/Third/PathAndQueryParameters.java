package Third;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

public class PathAndQueryParameters {

	@Test
	void testQueryAndPathParameters() {
		
		given()
			.pathParam("mypath", "users")   //pathparameters
			.queryParam("page",2)
			.queryParam("id",7)
		.when()
			.get("https://reqres.in/api/{mypath}")
		.then()
			.statusCode(200)
			.log().all();
	}
}
