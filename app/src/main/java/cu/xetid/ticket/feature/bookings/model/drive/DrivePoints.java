package cu.xetid.ticket.feature.bookings.model.drive;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Kotlin data class; defaults: originId = "", deliveryIds = emptyList(). */
public final class DrivePoints {
    private final String originId;
    private final List<String> deliveryIds;

    public DrivePoints() { this("", Collections.<String>emptyList()); }

    public DrivePoints(String originId, List<String> deliveryIds) {
        this.originId = Objects.requireNonNull(originId, "originId");
        this.deliveryIds = Objects.requireNonNull(deliveryIds, "deliveryIds");
    }

    public String getOriginId() { return originId; }
    public List<String> getDeliveryIds() { return deliveryIds; }

    public DrivePoints copy(String originId, List<String> deliveryIds) { return new DrivePoints(originId, deliveryIds); }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DrivePoints)) return false;
        DrivePoints other = (DrivePoints) o;
        return originId.equals(other.originId) && deliveryIds.equals(other.deliveryIds);
    }

    @Override public int hashCode() { return originId.hashCode() * 31 + deliveryIds.hashCode(); }

    @Override public String toString() { return "DrivePoints(originId=" + originId + ", deliveryIds=" + deliveryIds + ")"; }
}
