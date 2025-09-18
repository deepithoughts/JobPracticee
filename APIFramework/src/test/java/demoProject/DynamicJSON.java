package demoProject;

import org.testng.annotations.*;

import files.Payload;

import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class DynamicJSON {
	
	
	@Test
	public void AddBookAPI()
	{
		RestAssured.baseURI="http://216.10.245.166";
		
		String response =given().header("Content-Type","application/json")
		.body(Payload.LibraryApi())
		
		.when().post("Library/Addbook.php")
		
		.then().assertThat().statusCode(200).extract().response().asString();
		
		
		JsonPath js= new JsonPath(response);
		String id =js.get("ID");
		System.out.println(id);
	}

}
