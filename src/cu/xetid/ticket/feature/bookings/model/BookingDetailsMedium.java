package cu.xetid.ticket.feature.bookings.model;

import p072h1.b;
import p086i9.f;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public final class BookingDetailsMedium {
    public static final int $stable = 0;
    private final String currency;
    private final boolean isDelivery;
    private final float price;
    private final int quantity;
    private final Integer ticketOrder;

    public BookingDetailsMedium(int i, float f, String str, Integer num, boolean z10) {
        this.quantity = i;
        this.price = f;
        this.currency = str;
        this.ticketOrder = num;
        this.isDelivery = z10;
    }

    public static /* synthetic */ BookingDetailsMedium copy$default(BookingDetailsMedium bookingDetailsMedium, int i, float f, String str, Integer num, boolean z10, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i = bookingDetailsMedium.quantity;
        }
        if ((i8 & 2) != 0) {
            f = bookingDetailsMedium.price;
        }
        float f4 = f;
        if ((i8 & 4) != 0) {
            str = bookingDetailsMedium.currency;
        }
        String str2 = str;
        if ((i8 & 8) != 0) {
            num = bookingDetailsMedium.ticketOrder;
        }
        Integer num2 = num;
        if ((i8 & 16) != 0) {
            z10 = bookingDetailsMedium.isDelivery;
        }
        return bookingDetailsMedium.copy(i, f4, str2, num2, z10);
    }

    public final int component1() {
        return this.quantity;
    }

    public final float component2() {
        return this.price;
    }

    public final String component3() {
        return this.currency;
    }

    public final Integer component4() {
        return this.ticketOrder;
    }

    public final boolean component5() {
        return this.isDelivery;
    }

    public final BookingDetailsMedium copy(int i, float f, String str, Integer num, boolean z10) {
        return new BookingDetailsMedium(i, f, str, num, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BookingDetailsMedium)) {
            return false;
        }
        BookingDetailsMedium bookingDetailsMedium = (BookingDetailsMedium) obj;
        return this.quantity == bookingDetailsMedium.quantity && Float.compare(this.price, bookingDetailsMedium.price) == 0 && k.a(this.currency, bookingDetailsMedium.currency) && k.a(this.ticketOrder, bookingDetailsMedium.ticketOrder) && this.isDelivery == bookingDetailsMedium.isDelivery;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final float getPrice() {
        return this.price;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final Integer getTicketOrder() {
        return this.ticketOrder;
    }

    public int hashCode() {
        int iZ = b.z(this.price, this.quantity * 31, 31);
        String str = this.currency;
        int iHashCode = (iZ + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.ticketOrder;
        return ((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + (this.isDelivery ? 1231 : 1237);
    }

    public final boolean isDelivery() {
        return this.isDelivery;
    }

    public String toString() {
        return "BookingDetailsMedium(quantity=" + this.quantity + ", price=" + this.price + ", currency=" + this.currency + ", ticketOrder=" + this.ticketOrder + ", isDelivery=" + this.isDelivery + ")";
    }

    public /* synthetic */ BookingDetailsMedium(int i, float f, String str, Integer num, boolean z10, int i8, f fVar) {
        this(i, f, str, num, (i8 & 16) != 0 ? false : z10);
    }
}
