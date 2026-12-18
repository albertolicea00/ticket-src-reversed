package cu.xetid.ticket.feature.bookings.model;

import java.util.Objects;

public final class BookingDetailsHeader {
    private final String imageUrl;
    private final String serviceName;
    private final String turn;
    private final String date;

    public BookingDetailsHeader(String imageUrl, String serviceName, String turn, String date) {
        this.imageUrl = imageUrl;
        this.serviceName = serviceName;
        this.turn = turn;
        this.date = date;
    }

    public String getImageUrl() { return imageUrl; }
    public String getServiceName() { return serviceName; }
    public String getTurn() { return turn; }
    public String getDate() { return date; }

    public BookingDetailsHeader copy(String imageUrl, String serviceName, String turn, String date) {
        return new BookingDetailsHeader(imageUrl, serviceName, turn, date);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BookingDetailsHeader)) return false;
        BookingDetailsHeader other = (BookingDetailsHeader) o;
        return Objects.equals(imageUrl, other.imageUrl) && Objects.equals(serviceName, other.serviceName)
                && Objects.equals(turn, other.turn) && Objects.equals(date, other.date);
    }

    @Override public int hashCode() {
        int result = Objects.hashCode(imageUrl);
        result = result * 31 + Objects.hashCode(serviceName);
        result = result * 31 + Objects.hashCode(turn);
        return result * 31 + Objects.hashCode(date);
    }

    @Override public String toString() {
        return "BookingDetailsHeader(imageUrl=" + imageUrl + ", serviceName=" + serviceName + ", turn=" + turn
                + ", date=" + date + ")";
    }
}
