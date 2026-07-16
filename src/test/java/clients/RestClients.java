package clients;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import specification.RequestSpecificationBuilder;
import specification.ResponseSpecificationBuilder;
public class RestClients {
	
	public Response get(String endpoint) {
		return RestAssured.given().spec(RequestSpecificationBuilder.getRequestSpecification())
		.when().get(endpoint).then().spec(ResponseSpecificationBuilder.jsonResponse())
		.extract().response();
	}
	
	public Response post(String endpoint, Object body, int statuscode) {
		return RestAssured.given().spec(RequestSpecificationBuilder.getRequestSpecification())
		.body(body)
		.when().post(endpoint).then().spec(ResponseSpecificationBuilder.statusCode(statuscode))
		.extract().response();
	}
	
	public Response patch(String endpoint, Object body, int statuscode) {
		return RestAssured.given().spec(RequestSpecificationBuilder.getRequestSpecification())
		.body(body)
		.when().patch(endpoint).then().spec(ResponseSpecificationBuilder.statusCode(statuscode))
		.extract().response();
	}
	
	public Response put(String endpoint, Object body, int statuscode) {
		return RestAssured.given().spec(RequestSpecificationBuilder.getRequestSpecification())
		.body(body)
		.when().put(endpoint).then().spec(ResponseSpecificationBuilder.statusCode(statuscode))
		.extract().response();
	}
	
	public Response delete(String endpoint, int statuscode) {
		return RestAssured.given().spec(RequestSpecificationBuilder.getRequestSpecification())
		.when().delete(endpoint).then().spec(ResponseSpecificationBuilder.statusCode(statuscode))
		.extract().response();
	}
	

}
