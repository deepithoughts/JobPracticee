package stepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import pojo.Employee;

public class EmployeeWthExample {

    RequestSpecification request = RestAssured.given();
    Response response;

    @When("user calls {string} with all details")
    public void user_calls_with_all_details(String url) {
            response=request.get(url);
    }
    @Then("id is {int} employee name is {string} empage is {int} empsal is {int}")
    public void id_is_employee_name_is_empage_is_empsal_is(Integer id, String empName, Integer empAge,Integer empSal) {
        JsonPath js = new JsonPath(String.valueOf(response));
        Employee e= new Employee();
        e.setId(js.get("id"));
        e.setEmployee_name(js.get("employee_name"));
        e.setEmployee_age(js.get("employee_age"));
        e.setEmployee_salary(js.get("employee_salary"));

        Assert.assertEquals(e.getId(),id);
        Assert.assertEquals(e.getEmployee_name(),empName);
        Assert.assertEquals(e.getEmployee_age(),empAge);
        Assert.assertEquals(e.getEmployee_salary(),empSal);


    }




}
