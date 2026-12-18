package cu.xetid.ticket.feature.bookings.model.drive;

import java.util.Objects;

public final class DeliveryPointUi {
    private final String name;
    private final String uuid;

    public DeliveryPointUi(String name, String uuid) {
        this.name = Objects.requireNonNull(name, "name");
        this.uuid = Objects.requireNonNull(uuid, "uuid");
    }

    public String getName() { return name; }
    public String getUuid() { return uuid; }

    public DeliveryPointUi copy(String name, String uuid) { return new DeliveryPointUi(name, uuid); }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DeliveryPointUi)) return false;
        DeliveryPointUi other = (DeliveryPointUi) o;
        return name.equals(other.name) && uuid.equals(other.uuid);
    }

    @Override public int hashCode() { return name.hashCode() * 31 + uuid.hashCode(); }

    @Override public String toString() { return "DeliveryPointUi(name=" + name + ", uuid=" + uuid + ")"; }
}
