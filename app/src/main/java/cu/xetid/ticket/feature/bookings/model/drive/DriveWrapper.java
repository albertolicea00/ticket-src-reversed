package cu.xetid.ticket.feature.bookings.model.drive;

import cu.xetid.ticket.recovered.TransportConduceData;
import java.util.Objects;

/** Kotlin data class pairing a conduce with its pick-up point. */
public final class DriveWrapper {
    private final TransportConduceData conduce;
    private final PickUpPointUi pickUpPointUi;

    public DriveWrapper(TransportConduceData conduce, PickUpPointUi pickUpPointUi) {
        this.conduce = Objects.requireNonNull(conduce, "conduce");
        this.pickUpPointUi = Objects.requireNonNull(pickUpPointUi, "pickUpPointUi");
    }

    public TransportConduceData getConduce() { return conduce; }
    public PickUpPointUi getPickUpPointUi() { return pickUpPointUi; }

    public DriveWrapper copy(TransportConduceData conduce, PickUpPointUi pickUpPointUi) {
        return new DriveWrapper(conduce, pickUpPointUi);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DriveWrapper)) return false;
        DriveWrapper other = (DriveWrapper) o;
        return conduce.equals(other.conduce) && pickUpPointUi.equals(other.pickUpPointUi);
    }

    @Override public int hashCode() { return conduce.hashCode() * 31 + pickUpPointUi.hashCode(); }

    @Override public String toString() {
        return "DriveWrapper(conduce=" + conduce + ", pickUpPointUi=" + pickUpPointUi + ")";
    }
}
