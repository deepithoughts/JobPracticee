import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

import files.PostPayload;

public class goRestProject {

	public static void main(String[] args) {

		//Post Method
		RestAssured.baseURI="https://gorest.co.in";
		
		given()
			.header("Authorization","9497de5176fb48c20ed73add52b2a0df7bde3082edbc29c657ef297cfc6912d6")
			.header("Content-Type","application/json")
			.body(PostPayload.AddUser())
		
		.when()
			.post("/public/v2/users")
			
		.then().log().all().assertThat().statusCode(200).body("scope",equalTo("active"))
		.header("Server", "cloudflare");
		
		//Get Method
		
		given()
		
		
		
		
	}

}
