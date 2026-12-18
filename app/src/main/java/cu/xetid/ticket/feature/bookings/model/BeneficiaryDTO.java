package cu.xetid.ticket.feature.bookings.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Kotlin data class; phone, email, address and dataAdditional default to null. */
public final class BeneficiaryDTO implements Parcelable {
    public static final Parcelable.Creator<BeneficiaryDTO> CREATOR = new Parcelable.Creator<BeneficiaryDTO>() {
        @Override public BeneficiaryDTO createFromParcel(Parcel in) {
            String name = in.readString();
            String lastName = in.readString();
            String dni = in.readString();
            String phone = in.readString();
            String email = in.readString();
            String address = in.readString();
            Map<String, String> dataAdditional = null;
            if (in.readInt() != 0) {
                int size = in.readInt();
                dataAdditional = new LinkedHashMap<>(size);
                for (int i = 0; i != size; i++) dataAdditional.put(in.readString(), in.readString());
            }
            return new BeneficiaryDTO(name, lastName, dni, phone, email, address, dataAdditional);
        }
        @Override public BeneficiaryDTO[] newArray(int size) { return new BeneficiaryDTO[size]; }
    };

    private final String name;
    private final String lastName;
    private final String dni;
    private final String phone;
    private final String email;
    private final String address;
    private final Map<String, String> dataAdditional;

    public BeneficiaryDTO(String name, String lastName, String dni, String phone, String email,
                          String address, Map<String, String> dataAdditional) {
        this.name = Objects.requireNonNull(name, "name");
        this.lastName = Objects.requireNonNull(lastName, "lastName");
        this.dni = Objects.requireNonNull(dni, "dni");
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.dataAdditional = dataAdditional;
    }

    public String getName() { return name; }
    public String getLastName() { return lastName; }
    public String getDni() { return dni; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }
    public Map<String, String> getDataAdditional() { return dataAdditional; }

    public BeneficiaryDTO copy(String name, String lastName, String dni, String phone, String email,
                               String address, Map<String, String> dataAdditional) {
        return new BeneficiaryDTO(name, lastName, dni, phone, email, address, dataAdditional);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BeneficiaryDTO)) return false;
        BeneficiaryDTO other = (BeneficiaryDTO) o;
        return name.equals(other.name) && lastName.equals(other.lastName) && dni.equals(other.dni)
                && Objects.equals(phone, other.phone) && Objects.equals(email, other.email)
                && Objects.equals(address, other.address) && Objects.equals(dataAdditional, other.dataAdditional);
    }

    @Override public int hashCode() {
        int result = name.hashCode();
        result = result * 31 + lastName.hashCode();
        result = result * 31 + dni.hashCode();
        result = result * 31 + Objects.hashCode(phone);
        result = result * 31 + Objects.hashCode(email);
        result = result * 31 + Objects.hashCode(address);
        return result * 31 + Objects.hashCode(dataAdditional);
    }

    @Override public String toString() {
        return "BeneficiaryDTO(name=" + name + ", lastName=" + lastName + ", dni=" + dni + ", phone=" + phone
                + ", email=" + email + ", address=" + address + ", dataAdditional=" + dataAdditional + ")";
    }

    @Override public int describeContents() { return 0; }

    @Override public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(name);
        dest.writeString(lastName);
        dest.writeString(dni);
        dest.writeString(phone);
        dest.writeString(email);
        dest.writeString(address);
        if (dataAdditional == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(dataAdditional.size());
        for (Map.Entry<String, String> entry : dataAdditional.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
    }
}
