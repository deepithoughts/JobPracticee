package demoProject;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import files.Payload;

public class Basics {

	public static void main(String[] args) {

		//Adding an Employee
		
		RestAssured.baseURI="https://dummy.restapiexample.com";
		
		String response= given().log().all().header("Content-Type","application/json")
		
		.body(Payload.AddEmployee())
		
		.when().post("api/v1/create")
		
		.then().assertThat().statusCode(200).body("message", equalTo("Successfully! Record has been added."))
		.header("Server","Apache").extract().response().asString();
		
		//Print the Response
		System.out.println(response);
		
		//Extract the ID to Retrieve the Employee details and Update it and Delete it
		JsonPath js = new JsonPath(response);
		String id = js.getString("data.id");
		//Print the Extracted ID from the repsonse Body
		System.out.println(id);
		
		//Updating the Employee Detail with ID received above
		
		given().log().all().header("Content-Type","application/json")
		.body("{\r\n"
				+ "    \"id\": "+id+",\r\n"
				+ "    \"employee_name\": \"SEVENTY NINE\",\r\n"
				+ "    \"employee_salary\": 7999999999,\r\n"
				+ "    \"employee_age\": 79,\r\n"
				+ "    \"profile_image\": \"\"\r\n"
				+ "}")
		
		.when().put("api/v1/update/id")
		.then().log().all().statusCode(200)
		.body("message", equalTo("Successfully! Record has been added."));
	
		
		//Get Employee Details using ID
		String getResponse = given().log().all().header("Content-Type","application/json")
		.when().get("api/v1/employee/id")
		.then().log().all().assertThat().statusCode(200).extract().response().asString();
		
		JsonPath js1= new JsonPath(getResponse);
		String getID=js1.get(id);
		System.out.println(getID);
		
		
	}

}
