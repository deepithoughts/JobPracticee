import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;


public class DeleteUserRequest {

	public static void main(String[] args) {

		//Delete User Request
		RestAssured.baseURI="https://gorest.co.in";
		
		given().log().all().header("Content-Type","application/json")
		
		.when().delete("public/v2/users/id")
		
		.then().log().all().assertThat().statusCode(204);
		
		
	}

}
