package cu.xetid.ticket.feature.bookings.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/** Kotlin data class; defaults: turn = null, price = 0f, currency = null. */
public final class BookingQr implements Parcelable {
    public static final Parcelable.Creator<BookingQr> CREATOR = new Parcelable.Creator<BookingQr>() {
        @Override public BookingQr createFromParcel(Parcel in) {
            return new BookingQr(in.readInt(), in.readInt(), in.readInt(), in.readString(), in.readString(),
                    in.readFloat(), in.readString(), BeneficiaryDTO.CREATOR.createFromParcel(in));
        }
        @Override public BookingQr[] newArray(int size) { return new BookingQr[size]; }
    };

    private final int id;
    private final int serviceId;
    private final int quantity;
    private final String turn;
    private final String date;
    private final float price;
    private final String currency;
    private final BeneficiaryDTO beneficiary;

    public BookingQr(int id, int serviceId, int quantity, String turn, String date, float price, String currency,
                     BeneficiaryDTO beneficiary) {
        this.id = id;
        this.serviceId = serviceId;
        this.quantity = quantity;
        this.turn = turn;
        this.date = Objects.requireNonNull(date, "date");
        this.price = price;
        this.currency = currency;
        this.beneficiary = Objects.requireNonNull(beneficiary, "beneficiary");
    }

    public int getId() { return id; }
    public int getServiceId() { return serviceId; }
    public int getQuantity() { return quantity; }
    public String getTurn() { return turn; }
    public String getDate() { return date; }
    public float getPrice() { return price; }
    public String getCurrency() { return currency; }
    public BeneficiaryDTO getBeneficiary() { return beneficiary; }

    public BookingQr copy(int id, int serviceId, int quantity, String turn, String date, float price, String currency,
                          BeneficiaryDTO beneficiary) {
        return new BookingQr(id, serviceId, quantity, turn, date, price, currency, beneficiary);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BookingQr)) return false;
        BookingQr other = (BookingQr) o;
        return id == other.id && serviceId == other.serviceId && quantity == other.quantity
                && Objects.equals(turn, other.turn) && date.equals(other.date)
                && Float.compare(price, other.price) == 0 && Objects.equals(currency, other.currency)
                && beneficiary.equals(other.beneficiary);
    }

    @Override public int hashCode() {
        int result = id;
        result = result * 31 + serviceId;
        result = result * 31 + quantity;
        result = result * 31 + Objects.hashCode(turn);
        result = result * 31 + date.hashCode();
        result = result * 31 + Float.hashCode(price);
        result = result * 31 + Objects.hashCode(currency);
        return result * 31 + beneficiary.hashCode();
    }

    @Override public String toString() {
        return "BookingQr(id=" + id + ", serviceId=" + serviceId + ", quantity=" + quantity + ", turn=" + turn
                + ", date=" + date + ", price=" + price + ", currency=" + currency + ", beneficiary=" + beneficiary + ")";
    }

    @Override public int describeContents() { return 0; }

    @Override public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeInt(serviceId);
        dest.writeInt(quantity);
        dest.writeString(turn);
        dest.writeString(date);
        dest.writeFloat(price);
        dest.writeString(currency);
        beneficiary.writeToParcel(dest, flags);
    }
}
