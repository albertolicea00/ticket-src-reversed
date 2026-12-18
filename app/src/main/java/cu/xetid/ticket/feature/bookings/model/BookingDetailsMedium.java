package cu.xetid.ticket.feature.bookings.model;

import java.util.Objects;

/** Kotlin data class; default: isDelivery = false. */
public final class BookingDetailsMedium {
    private final int quantity;
    private final float price;
    private final String currency;
    private final Integer ticketOrder;
    private final boolean isDelivery;

    public BookingDetailsMedium(int quantity, float price, String currency, Integer ticketOrder, boolean isDelivery) {
        this.quantity = quantity;
        this.price = price;
        this.currency = currency;
        this.ticketOrder = ticketOrder;
        this.isDelivery = isDelivery;
    }

    public int getQuantity() { return quantity; }
    public float getPrice() { return price; }
    public String getCurrency() { return currency; }
    public Integer getTicketOrder() { return ticketOrder; }
    public boolean isDelivery() { return isDelivery; }

    public BookingDetailsMedium copy(int quantity, float price, String currency, Integer ticketOrder, boolean isDelivery) {
        return new BookingDetailsMedium(quantity, price, currency, ticketOrder, isDelivery);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BookingDetailsMedium)) return false;
        BookingDetailsMedium other = (BookingDetailsMedium) o;
        return quantity == other.quantity && Float.compare(price, other.price) == 0
                && Objects.equals(currency, other.currency) && Objects.equals(ticketOrder, other.ticketOrder)
                && isDelivery == other.isDelivery;
    }

    @Override public int hashCode() {
        int result = quantity;
        result = result * 31 + Float.hashCode(price);
        result = result * 31 + Objects.hashCode(currency);
        result = result * 31 + Objects.hashCode(ticketOrder);
        return result * 31 + Boolean.hashCode(isDelivery);
    }

    @Override public String toString() {
        return "BookingDetailsMedium(quantity=" + quantity + ", price=" + price + ", currency=" + currency
                + ", ticketOrder=" + ticketOrder + ", isDelivery=" + isDelivery + ")";
    }
}
