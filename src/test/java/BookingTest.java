import org.junit.jupiter.api.Test;

import java.io.IOException;

public class BookingTest {

    BookingEndpoint bookingEndpoint = new BookingEndpoint();

    @Test
    public void testCreateToken(){
        bookingEndpoint.getToken();
    }

    @Test
    public void testGetBooking() {
        bookingEndpoint.getAllBookings();
    }

    @Test
    public void testGetBookingId() {
        bookingEndpoint.getBookingsId();
    }

    @Test
    public void testCreateBooking() throws IOException {
        bookingEndpoint.createBookings();
    }

    @Test
    public void testUpdateBooking() {
        //Manutenção
    }

    @Test
    public void testPartialUpdateBooking() {
        //Manutenção
    }

    @Test
    public void testDeleteBooking() {
        //Manutenção
    }
}
