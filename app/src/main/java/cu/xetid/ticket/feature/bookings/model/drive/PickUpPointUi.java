package cu.xetid.ticket.feature.bookings.model.drive;

import java.util.Objects;

public final class PickUpPointUi {
    private final String name;
    private final String uuid;
    private final String deliveryAssigned;

    public PickUpPointUi(String name, String uuid, String deliveryAssigned) {
        this.name = Objects.requireNonNull(name, "name");
        this.uuid = Objects.requireNonNull(uuid, "uuid");
        this.deliveryAssigned = Objects.requireNonNull(deliveryAssigned, "deliveryAssigned");
    }

    public String getName() { return name; }
    public String getUuid() { return uuid; }
    public String getDeliveryAssigned() { return deliveryAssigned; }

    public PickUpPointUi copy(String name, String uuid, String deliveryAssigned) {
        return new PickUpPointUi(name, uuid, deliveryAssigned);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PickUpPointUi)) return false;
        PickUpPointUi other = (PickUpPointUi) o;
        return name.equals(other.name) && uuid.equals(other.uuid) && deliveryAssigned.equals(other.deliveryAssigned);
    }

    @Override public int hashCode() { return (name.hashCode() * 31 + uuid.hashCode()) * 31 + deliveryAssigned.hashCode(); }

    @Override public String toString() {
        return "PickUpPointUi(name=" + name + ", uuid=" + uuid + ", deliveryAssigned=" + deliveryAssigned + ")";
    }
}
