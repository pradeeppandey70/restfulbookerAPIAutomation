package api;

import clients.RestClients;
import io.restassured.response.Response;
import models.request.BookingRequests;

public class BookingAPI {
	
	private final RestClients restClient = new RestClients();
    private static final String BOOKING = "/booking";

    public Response createBooking(BookingRequests request){

        return restClient.post(BOOKING, request, 200);

    }
    
    public Response getBooking(int bookingId){

        return restClient.get(BOOKING + "/" + bookingId);

    }
    
    public Response updateBooking(int bookingId, BookingAPI request, int statuscode){

		return restClient.put(
		BOOKING + "/" + bookingId,
		request,
		statuscode);
			
	}
    
    public Response partialUpdate(int bookingId, Object request, int statuscode, String token){

		return restClient.patch(
		BOOKING + "/" + bookingId,
		request,
		statuscode);
   }
    
    public Response deleteBooking(int bookingId,int statuscode){

		return restClient.delete(
		BOOKING + "/" + bookingId, 201);

}

}
