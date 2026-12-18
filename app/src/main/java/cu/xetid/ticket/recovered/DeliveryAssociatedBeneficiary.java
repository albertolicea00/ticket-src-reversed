package cu.xetid.ticket.recovered;

import java.util.Objects;

/** Recovered from obfuscated {@code Y4.h}; name from toString(). The APK does not null-check email. */
public final class DeliveryAssociatedBeneficiary {
    private final String dni;
    private final String phone;
    private final String address;
    private final String name;
    private final String lastname;
    private final String email;

    public DeliveryAssociatedBeneficiary(String dni, String phone, String address, String name, String lastname,
                                         String email) {
        this.dni = Objects.requireNonNull(dni, "dni");
        this.phone = Objects.requireNonNull(phone, "phone");
        this.address = Objects.requireNonNull(address, "address");
        this.name = Objects.requireNonNull(name, "name");
        this.lastname = Objects.requireNonNull(lastname, "lastname");
        this.email = email;
    }

    public String getDni() { return dni; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public String getName() { return name; }
    public String getLastname() { return lastname; }
    public String getEmail() { return email; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DeliveryAssociatedBeneficiary)) return false;
        DeliveryAssociatedBeneficiary other = (DeliveryAssociatedBeneficiary) o;
        return dni.equals(other.dni) && phone.equals(other.phone) && address.equals(other.address)
                && name.equals(other.name) && lastname.equals(other.lastname) && Objects.equals(email, other.email);
    }

    @Override public int hashCode() {
        int result = dni.hashCode();
        result = result * 31 + phone.hashCode();
        result = result * 31 + address.hashCode();
        result = result * 31 + name.hashCode();
        result = result * 31 + lastname.hashCode();
        return result * 31 + email.hashCode();
    }

    @Override public String toString() {
        return "DeliveryAssociatedBeneficiary(dni=" + dni + ", phone=" + phone + ", address=" + address
                + ", name=" + name + ", lastname=" + lastname + ", email=" + email + ")";
    }
}
