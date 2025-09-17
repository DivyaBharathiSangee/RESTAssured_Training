package Third;
import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
public class HeadersDemo {

	//@Test
		void testHeadrers() {
			given()
			
			.when()
				.get("https://www.google.com/")
				
			.then()
				.header("Content_Type", "text/html;charset=ISO-8859-1")
				.header("Content-Encoding", "gzip");
				
		}
	
	@Test
	void testHeadrersInfo() {
		
		Response res=given()
		
					.when()
						.get("https://www.google.com/");
			
		System.out.println("Value of content-type-----"+res.getHeader("Content-type"));
		
		Headers myheaders=res.getHeaders();
		for(Header hd:myheaders) {
			System.out.println(hd.getName());
		}
		//log.all() 
		//log.body() -- only response 
		//log.cookie() -- only cookie 
		//log.headers() -- only header
		
}
	}
