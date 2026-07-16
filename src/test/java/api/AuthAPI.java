package api;

import clients.RestClients;
import io.restassured.response.Response;
import models.request.AuthRequest;

public class AuthAPI {
	
	private final RestClients restClient = new RestClients();
	private static  final String Auth = "/auth";
	
	
	public Response createToken(AuthRequest request) {
		return restClient.post(Auth, request, 200);
	}
	
	

}
