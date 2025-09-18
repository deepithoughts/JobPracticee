package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import pojo.Beeceptor;

import static io.restassured.RestAssured.given;

public class UserWithExample {

    RequestSpecification request;
    Response response;

    @Given("Get all User Details")
    public void get_all_user_details() {
        RestAssured.baseURI="https://fake-json-api.mock.beeceptor.com/";
        request=given();

    }
    @When("user calls {string} to get all details")
    public void user_calls_to_get_all_details(String url) {
        response=request.get(url);
    }

    @Then("the API call got success with status code {int}")
    public void theAPICallGotSuccessWithStatusCode(int a) {

        Assert.assertEquals(200,response.getStatusCode());
    }

    @Then("id is {int} name is {string} country is {string} company is {string}")
    public void id_is_name_is_country_is_company_is(Integer id, String userName, String userCompany, String userCountry) {
        JsonPath js = new JsonPath(response.getBody().asString());
        Beeceptor be = new Beeceptor();
        be.setId(js.get("id"));
        be.setName(js.get("name"));
        be.setCountry(js.get("country"));
        be.setCompany(js.get("company"));

        Assert.assertEquals(be.getId(),id);
        Assert.assertEquals(be.getName(),userName);
        Assert.assertEquals(be.getCompany(),userCompany);
        Assert.assertEquals(be.getCountry(),userCountry);
    }




    }



