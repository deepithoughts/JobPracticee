package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.Assert;

import java.util.Optional;

import static io.restassured.RestAssured.given;

public class GFetchEmployee {

    RequestSpecification request;
    Response response;
    int statusCode;


    @Given("Employee id to fetch it")
    public void employee_id_to_fetch_it() {
        RestAssured.baseURI="https://dummy.restapiexample.com/";
        request=given();
    }

    @When("user calls {string} with GET API")
    public void user_calls_with_get_api(String id) {
        response=request.get(id);
    }

    @Then("receive status code as {string}")
    public void receive_status_code_as(String int1) {
        Assert.assertEquals(Integer.parseInt(int1),response.getStatusCode());
    }



}
