package stepdefinition;

import static io.restassured.RestAssured.baseURI;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.*;
public class Ninzascenariooutline {

			Response response;
		   @Given("Base URI is set for NinjaTask")
		   public void CreatingProject() {
			   
		       baseURI = "http://49.249.28.218:8091";
		      

		   }
		   @When("User creates project with {string} {string} {string} {string}")
		   public void createProject(String createdBy, String projectName, String status, String teamSize) {

		       String body = "{\n" +
		               "  \"createdBy\": \"" + createdBy + "\",\n" +
		               "  \"projectName\": \"" + projectName + "\",\n" +
		               "  \"status\": \"" + status + "\",\n" +
		               "  \"teamSize\": " + teamSize + "\n" +
		               "}";

		       response = RestAssured
		               .given()
		               .contentType(ContentType.JSON)
		               .body(body)
		               .when()
		               .post("/addProject");
		       response.prettyPrint();
		   }
		   @Then("response status should be 201 for NinjaTask")
		   public void TaskStatusCode() {
			   response.then().statusCode(201);
		   }
		   

		}



