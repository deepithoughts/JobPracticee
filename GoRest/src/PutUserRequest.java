import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import files.UpdatePayload;


public class PutUserRequest {

	public static void main(String[] args) {

		//Update user request
		RestAssured.baseURI="https://gorest.co.in";
		
		given().header("Content-Type", "application/json")
		.body(UpdatePayload.UpdateUser())
		
		.when().put("public/v2/users/id")
		
		.then().log().all().assertThat().statusCode(200);
		
		
		
	}

}
