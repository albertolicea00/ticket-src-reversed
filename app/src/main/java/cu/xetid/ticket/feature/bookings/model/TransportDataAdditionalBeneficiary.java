package cu.xetid.ticket.feature.bookings.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/** Kotlin data class; every field defaults to "". */
public final class TransportDataAdditionalBeneficiary implements Parcelable {
    public static final Parcelable.Creator<TransportDataAdditionalBeneficiary> CREATOR =
            new Parcelable.Creator<TransportDataAdditionalBeneficiary>() {
        @Override public TransportDataAdditionalBeneficiary createFromParcel(Parcel in) {
            return new TransportDataAdditionalBeneficiary(in.readString(), in.readString(), in.readString(),
                    in.readString(), in.readString(), in.readString());
        }
        @Override public TransportDataAdditionalBeneficiary[] newArray(int size) {
            return new TransportDataAdditionalBeneficiary[size];
        }
    };

    @SerializedName("ci")
    private final String dni;
    @SerializedName("telefono")
    private final String phone;
    @SerializedName("direccion")
    private final String address;
    @SerializedName("nombre")
    private final String name;
    @SerializedName("apellidos")
    private final String lastName;
    @SerializedName("email")
    private final String email;

    public TransportDataAdditionalBeneficiary() { this("", "", "", "", "", ""); }

    public TransportDataAdditionalBeneficiary(String dni, String phone, String address, String name, String lastName,
                                              String email) {
        this.dni = Objects.requireNonNull(dni, "dni");
        this.phone = Objects.requireNonNull(phone, "phone");
        this.address = Objects.requireNonNull(address, "address");
        this.name = Objects.requireNonNull(name, "name");
        this.lastName = Objects.requireNonNull(lastName, "lastName");
        this.email = Objects.requireNonNull(email, "email");
    }

    public String getDni() { return dni; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public String getName() { return name; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }

    public TransportDataAdditionalBeneficiary copy(String dni, String phone, String address, String name,
                                                   String lastName, String email) {
        return new TransportDataAdditionalBeneficiary(dni, phone, address, name, lastName, email);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TransportDataAdditionalBeneficiary)) return false;
        TransportDataAdditionalBeneficiary other = (TransportDataAdditionalBeneficiary) o;
        return dni.equals(other.dni) && phone.equals(other.phone) && address.equals(other.address)
                && name.equals(other.name) && lastName.equals(other.lastName) && email.equals(other.email);
    }

    @Override public int hashCode() {
        int result = dni.hashCode();
        result = result * 31 + phone.hashCode();
        result = result * 31 + address.hashCode();
        result = result * 31 + name.hashCode();
        result = result * 31 + lastName.hashCode();
        return result * 31 + email.hashCode();
    }

    @Override public String toString() {
        return "TransportDataAdditionalBeneficiary(dni=" + dni + ", phone=" + phone + ", address=" + address
                + ", name=" + name + ", lastName=" + lastName + ", email=" + email + ")";
    }

    @Override public int describeContents() { return 0; }

    @Override public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(dni);
        dest.writeString(phone);
        dest.writeString(address);
        dest.writeString(name);
        dest.writeString(lastName);
        dest.writeString(email);
    }
}
