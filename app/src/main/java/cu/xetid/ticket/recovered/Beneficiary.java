package cu.xetid.ticket.recovered;

import java.util.Map;
import java.util.Objects;

/**
 * Recovered from obfuscated {@code t5.a}; name from toString(). Map type matches BeneficiaryDTO, which
 * MappersKt.toDTO fills from this class. The APK keeps only an R8-specialized copy for address and
 * dataAdditional, so no copy() is rebuilt here.
 */
public final class Beneficiary {
    private final String name;
    private final String lastName;
    private final String dni;
    private final String phone;
    private final String email;
    private final String address;
    private final Map<String, String> dataAdditional;

    public Beneficiary(String name, String lastName, String dni, String phone, String email, String address,
                       Map<String, String> dataAdditional) {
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

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Beneficiary)) return false;
        Beneficiary other = (Beneficiary) o;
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
        return "Beneficiary(name=" + name + ", lastName=" + lastName + ", dni=" + dni + ", phone=" + phone
                + ", email=" + email + ", address=" + address + ", dataAdditional=" + dataAdditional + ")";
    }
}
