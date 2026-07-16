package specification;

import base.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class RequestSpecificationBuilder {

	private RequestSpecificationBuilder() {

	}

	public static RequestSpecification getRequestSpecification() {
		
		return new RequestSpecBuilder().setBaseUri(ConfigReader.getProperty("baseurl")).setContentType(ContentType.JSON).setAccept(ContentType.JSON).log(LogDetail.ALL).build();
	}
}
	
