package First;
import org.json.JSONTokener;
import org.testng.annotations.Test;

import Second.Pojo_PostRequest;
import org.json.JSONObject;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.File.*;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
public class PostRequestBody {

	//@Test
	void testhostusingHashMap() {
		
		HashMap data=new HashMap<>();
		data.put("firstname", "divya");
		data.put("lastname", "bharathy");
		data.put("gender", "female");
		String addarray[]= {"C","hhh"};
		data.put("address", addarray);
		
		given()
			.contentType("application/json")
			.body(data)
		.when()
			.post("http://localhost:3000/people")
		.then()
			.statusCode(201)
			.body("firstname", equalTo("divya"))
			.body("lastname",equalTo("bharathy"))
			.header("Content-Type", "application/json")
			.log().all();
	}
	
	//@Test
	void testhostusingOrgJson() {
		
		JSONObject data=new JSONObject();
		data.put("firstname", "divya");
		data.put("lastname", "bharathy");
		String courseArr[]= {"Java","thanjavur"};
		data.put("address", courseArr);
		given()
			.contentType("application/json")
			.body(data.toString())
		.when()
			.post("http://localhost:3000/people")
		.then()
			.statusCode(201)
			.body("firstname", equalTo("divya"))
			.body("lastname",equalTo("bharathy"))
			.header("Content-Type", "application/json")
			.log().all();
	}
	//@Test
	void testhostusingPojo() {
		
		Pojo_PostRequest data=new Pojo_PostRequest();
		data.setFirstname("Georgia");
		data.setLastname("Miller");
		data.setGender("Female");
		String coursearr[]= {"English","French"};
		data.setCourses(coursearr);
		given()
			.contentType("application/json")
			.body(data)
		.when()
			.post("http://localhost:3000/people")
		.then()
			.statusCode(201)
			.header("Content-Type", "application/json")
			.log().all();
	}
	@Test
	void testhostusingExternalJson() throws FileNotFoundException {
		File f=new File(".\\body.json");
		FileReader fr=new FileReader(f);
		JSONTokener jt=new JSONTokener(fr);
		JSONObject data =new JSONObject(jt);
		given()
			.contentType("application/json")
			.body(data.toString())
		.when()
			.post("http://localhost:3000/people")
		.then()
			.statusCode(201)
			
			.header("Content-Type", "application/json")
			.log().all();
	}
}
