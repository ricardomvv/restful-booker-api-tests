import org.junit.jupiter.api.Test;

import java.io.IOException;

public class BookingTest {

    BookingEndpoint bookingEndpoint = new BookingEndpoint();

    @Test
    public void testCreateToken() {
        bookingEndpoint.getToken();
    }

    @Test
    public void testGetBooking() {
        bookingEndpoint.getAllBookings();
    }

    @Test
    public void testGetBookingId() throws IOException {
        int bookingId = bookingEndpoint.createBookings();
        bookingEndpoint.getBookingsId(bookingId);
    }

    @Test
    public void testCreateBooking() throws IOException {
        bookingEndpoint.createBookings();
    }

    @Test
    public void testUpdateBooking() throws IOException {

        int bookingId = bookingEndpoint.createBookings();
        String token = bookingEndpoint.getToken();

        bookingEndpoint.updateBooking(bookingId, token);
    }

    @Test
    public void testPartialUpdateBooking() throws IOException {
        int bookingId = bookingEndpoint.createBookings();
        String token = bookingEndpoint.getToken();

        bookingEndpoint.partialUpdateBooking(bookingId, token);
    }

    @Test
    public void testDeleteBooking() throws IOException {
        int bookingId = bookingEndpoint.createBookings();
        String token = bookingEndpoint.getToken();

        bookingEndpoint.deleteBooking(bookingId, token);
    }
}
