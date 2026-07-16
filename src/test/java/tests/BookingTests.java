package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.BookingAPI;
import io.restassured.response.Response;
import models.request.BookingDates;
import models.request.BookingRequests;
import models.response.BookingResponse;

public class BookingTests {
	
	BookingAPI bookingapi = new BookingAPI();
	@Test
	public void verifyCreateBooking() {
			
		BookingDates bookingDates = new BookingDates();
		bookingDates.setCheckin("10/10/2026");
		bookingDates.setCheckout("10/10/2026");
		
		BookingRequests bookingRequest = new BookingRequests();
        bookingRequest.setFirstname("John");
        bookingRequest.setLastname("Doe");
        bookingRequest.setTotalprice(250);
        bookingRequest.setDepositpaid(true);
        bookingRequest.setBookingdates(bookingDates);
        bookingRequest.setAdditionalneeds("Breakfast");
        
        Response response = bookingapi.createBooking(bookingRequest);
        
        BookingResponse bookingRes = response.as(BookingResponse.class);
        
        Assert.assertNotNull(bookingRes.getBookingid());
	}

}
