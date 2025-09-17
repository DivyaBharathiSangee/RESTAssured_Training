package Five;

import java.io.File;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

public class FileUploadDownload {

	@Test
	void singleFileUpload()
	{
		File myfile=new File("loaction");
		given()
			.multiPart("file",myfile)
		.when()
			.post("http://localhost:8080/uploadfile")
		.then()
			.statusCode(200)
			.body("filename", equalTo("myfile.txt"));
			
	}
	@Test
	void MultipleFileUpload()
	{
		File myfile1=new File("loaction");
		File myfile2=new File("loaction");
		File filearr[]= {myfile1,myfile2};
		given()
			.multiPart("file",myfile1)
			.multiPart("file",myfile2)
			.multiPart("files",filearr)
		.when()
			.post("http://localhost:8080/uploadfile")
		.then()
			.statusCode(200)
			.body("[0]filename", equalTo("myfile.txt"))
		    .body("[1]filename", equalTo("myfile.txt"));
			
	}
	
}
