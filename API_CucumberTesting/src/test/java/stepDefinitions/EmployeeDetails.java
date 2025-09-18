package stepDefinitions;

import static org.testng.Assert.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class EmployeeDetails {
	
	public int statuscode;
	public RequestSpecification httpRequest;
	public Response response;
	public int ResponseCode;	
	
	@Given("I hit the URL of the Employee API Endpoint")
	public void i_hit_the_url_of_the_employee_api_endpoint() {
		
	    RestAssured.baseURI= "https://dummy.restapiexample.com/api/v1/employees";
	}

	@When("I pass the URL of employee in the request")
	public void i_pass_the_url_of_employee_in_the_request() {
	    httpRequest=RestAssured.given();
	    response=httpRequest.get("data");
	    
	}

	@Then("I receive response code as {int}")
	public void i_receive_response_code_as(Integer int1) {
	    ResponseCode=response.getStatusCode();
	    assertEquals(ResponseCode, 200);
	}



}
