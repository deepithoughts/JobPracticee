import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;


public class GetUser {

	public static void main(String[] args) {
		
		RestAssured.baseURI="https://gorest.co.in/";
		
		given().log().all().header("Content-Type","application/json")
		.when().get("public/v2/users/id")
		.then().log().all().assertThat().statusCode(200);
		

}

}
