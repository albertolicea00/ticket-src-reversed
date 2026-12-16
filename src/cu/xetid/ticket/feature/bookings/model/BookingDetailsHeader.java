package cu.xetid.ticket.feature.bookings.model;

import A.y;
import p072h1.b;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public final class BookingDetailsHeader {
    public static final int $stable = 0;
    private final String date;
    private final String imageUrl;
    private final String serviceName;
    private final String turn;

    public BookingDetailsHeader(String str, String str2, String str3, String str4) {
        this.imageUrl = str;
        this.serviceName = str2;
        this.turn = str3;
        this.date = str4;
    }

    public static /* synthetic */ BookingDetailsHeader copy$default(BookingDetailsHeader bookingDetailsHeader, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bookingDetailsHeader.imageUrl;
        }
        if ((i & 2) != 0) {
            str2 = bookingDetailsHeader.serviceName;
        }
        if ((i & 4) != 0) {
            str3 = bookingDetailsHeader.turn;
        }
        if ((i & 8) != 0) {
            str4 = bookingDetailsHeader.date;
        }
        return bookingDetailsHeader.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.imageUrl;
    }

    public final String component2() {
        return this.serviceName;
    }

    public final String component3() {
        return this.turn;
    }

    public final String component4() {
        return this.date;
    }

    public final BookingDetailsHeader copy(String str, String str2, String str3, String str4) {
        return new BookingDetailsHeader(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BookingDetailsHeader)) {
            return false;
        }
        BookingDetailsHeader bookingDetailsHeader = (BookingDetailsHeader) obj;
        return k.a(this.imageUrl, bookingDetailsHeader.imageUrl) && k.a(this.serviceName, bookingDetailsHeader.serviceName) && k.a(this.turn, bookingDetailsHeader.turn) && k.a(this.date, bookingDetailsHeader.date);
    }

    public final String getDate() {
        return this.date;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getServiceName() {
        return this.serviceName;
    }

    public final String getTurn() {
        return this.turn;
    }

    public int hashCode() {
        String str = this.imageUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.serviceName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.turn;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.date;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        String str = this.imageUrl;
        String str2 = this.serviceName;
        return y.x(b.J("BookingDetailsHeader(imageUrl=", str, ", serviceName=", str2, ", turn="), this.turn, ", date=", this.date, ")");
    }
}
