package stepdefinition;
import static io.restassured.RestAssured.baseURI;
import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import ppojoclasses.Ninzacucumber;
public class Cucumberninzabodyfrompojo {

	    
	    Response response;

	    @Given("Base URI is set for NinjaTask")
	    public void setBaseURI() {
	        // Setting the Base URI for the NinjaTask API
	        baseURI = "http://49.249.28.218:8091";
	    }

	    @When("User creates project with {string} {string} {string} {string}")
	    public void createProjectWithPojo(String createdBy, String projectName, String status, String teamSize) {
	        int size = Integer.parseInt(teamSize);
	        
	        // Using your POJO class
	        Ninzacucumber projectBody = new Ninzacucumber();

	        response = RestAssured.given()
	                   .contentType(ContentType.JSON)
	                   .body(projectBody) // Jackson will now handle this!
	                   .post("/addProject");
	    
	        
	        // Print the response for debugging
	        System.out.println("Response for Project: " + projectName);
	        response.prettyPrint();
	    }

	    @Then("response status should be 201 for NinjaTask")
	    public void verifyStatusCode() {
	        // Validate that the project was successfully created
	        response.then().statusCode(201);
	    }
	}

