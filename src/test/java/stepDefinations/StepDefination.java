package stepDefinations;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojo.AddPlace;
import pojo.Location;
import resources.APIResources;
import resources.TestDataBuild;
import resources.Utils;

public class StepDefination extends Utils {
	
	RequestSpecification res;
	ResponseSpecification ressepc;
	Response response;
	TestDataBuild data = new TestDataBuild();
	static String place_id;

	@Given("Add Place Payload with {string} {string} {string}")
    public void add_place_payload_with(String name, String language, String address) throws IOException {
	
		//Create request specification object using given() method and set the request specification and request body
		res = given().spec(requestSpecification()).body(data.addPlacePayload(name, language, address));
	}
	
	@When("user calls {string} with {string} http request")
	public void user_calls_with_http_request(String resource, String method) {
	   
		
		ressepc = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
				
		//Create an enum object of APIResources and get the resource value from the enum using the string passed in the feature file
		//Constructor is called with the string value and the corresponding resource value is returned
		APIResources resourceAPI = APIResources.valueOf(resource);
		
		if(method.equalsIgnoreCase("POST")) {
			response = res.when().post(resourceAPI.getResource())
				    .then().spec(ressepc).extract().response();
		}
		else if(method.equalsIgnoreCase("GET")) {
			response = res.when().get(resourceAPI.getResource())
				    .then().spec(ressepc).extract().response();
		}
		else if(method.equalsIgnoreCase("DELETE")) {
			response = res.when().delete(resourceAPI.getResource())
				    .then().spec(ressepc).extract().response();
		}
	
	}
	
	@Then("API call is success with status code {int}")
	public void api_call_is_success_with_status_code(Integer int1) {
		
	    assertEquals(response.getStatusCode(),200);
	}
	
	@Then("{string} in response body is {string}")
	public void in_response_body_is(String keyValue, String ExpectedValue) {

	  assertEquals(getJsonPath(response,keyValue),ExpectedValue);  
	}

	@Then("verify place_id created maps to {string} using {string}")
	public void verify_place_id_created_maps_to_using(String expectedName, String resource) throws IOException {
		
		place_id=getJsonPath(response, "place_id");
		res = given().spec(requestSpecification()).queryParam("place_id", place_id);
		user_calls_with_http_request(resource, "GET");
		String actualname=getJsonPath(response, "name");
		assertEquals(actualname, expectedName);

	}

	@Given("DeletePlace Payload")
	public void delete_place_payload() throws IOException {
	    
		res = given().spec(requestSpecification()).body(data.deletePlacePayload(place_id));

	}

}
