package stepdefinition;
import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import java.util.HashMap;
import java.util.Map;
import static io.restassured.RestAssured.*;
public class Ninzaemp {


	public static class ninzaemp {
		    static Response response;

		    @Given("BaseURL is set")
		    public void set_base_uri() {
		        RestAssured.baseURI = "http://49.249.28.218:8091";
		    }

		    @When("I send POST request to create employee with {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, and {string}")
		    public void i_send_post_request_to_create_employee_with_and(String designation, String dob, String email, 
		                                                                String empName, String experience, String mobileNo, 
		                                                                String project, String role, String username) {
		        
		        Map<String, Object> body = new HashMap<>();
		        body.put("designation", designation);
		        body.put("dob", dob);
		        body.put("email", email);
		        body.put("empName", empName);
		        body.put("experience", experience);
		        body.put("mobileNo", mobileNo);
		        body.put("project", project);
		        body.put("role", role);
		        body.put("username", username);

		        response = given()
		                    .contentType(ContentType.JSON)
		                    .body(body)
		                  .when()
		                    .post("/employees");
		        
		        response.then().log().all();
		    }

		    @Then("the statuscode should be {int}")
		    public void verify_message(int scode) {
		   
		        response.then().log().all().statusCode(scode);
		    }

		    @And("employee {string} should be visible in the system")
		    public void verify_visibility(String empName) {
		        String actualName = response.jsonPath().getString("employeeName");
		        Assert.assertEquals(actualName, empName);
		    }
		}

}
