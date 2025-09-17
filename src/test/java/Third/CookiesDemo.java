package Third;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.*;


public class CookiesDemo {

	//@Test
	void testCookies() {
		given()
		
		.when()
			.get("https://www.google.com/")
			
		.then()
			.cookie("AEC","AVh_V2g7m0Jc3ia1Da-x2mHuYVQ9be84MlfBUi0QWWPcKY78m5YzN39DJQ")
			.log().all();
	}
	@Test
	void testCookiesInfo() {
	
		Response res=given()
		.when()
			.get("https://www.google.com/");
		
		//String Cookie_value=res.getCookie("AEC");
		//System.out.println("value of cookie is---"+Cookie_value);
		
		Map<String,String> Cookies_value= res.getCookies();
		System.out.println(Cookies_value.keySet());
		for(String k:Cookies_value.keySet())
		{
			String Cookie_value=res.getCookie(k);
			System.out.println(k+"     "+Cookie_value);
		}
		
	}
}
