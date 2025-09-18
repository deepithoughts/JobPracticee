package stepDefinitions;

import files.Payload;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.Assert;

import java.util.Optional;

import static io.restassured.RestAssured.given;

public class CreateEmployee {

    RequestSpecification request;
    Response response;
    int statusCode;

    @Given("Create new Employee Detail")
    public void createNewEmployeeDetail() {
        RestAssured.baseURI="https://dummy.restapiexample.com/";
        request=given();
        request.header("Content-Type","application/json");
    }

    @When("user calls {string} with POST HTTP Request")
    public void user_calls_with_post_http_request(String id) {
        response =request.body(Payload.AddEmployee()).post(id);
    }

    @Then("receive status code as {int}")
    public void receive_status_code_as(Integer int1) {
        Assert.assertEquals(int1, Optional.of(response.getStatusCode()).get());
    }


}
