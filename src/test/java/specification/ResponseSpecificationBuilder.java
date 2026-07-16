package specification;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.ResponseSpecification;

public class ResponseSpecificationBuilder {

	private ResponseSpecificationBuilder() {

	}

	public static ResponseSpecification jsonResponse() {
		return new ResponseSpecBuilder().expectContentType(ContentType.JSON).log(LogDetail.ALL).build();
	}
	
	public static ResponseSpecification statusCode(int statusCode) {
		return new ResponseSpecBuilder().expectStatusCode(statusCode).build();
	}

}
