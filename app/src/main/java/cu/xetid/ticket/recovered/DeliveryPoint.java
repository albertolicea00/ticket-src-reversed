package cu.xetid.ticket.recovered;

import java.util.List;
import java.util.Objects;

/**
 * Recovered from obfuscated {@code Y4.i}; name from toString(). List element types come from
 * TransportDataAdditionalKt.asUi, which passes both lists to {@code List<String>} parameters. The APK does not
 * null-check identification or description, but hashCode() dereferences both.
 */
public final class DeliveryPoint {
    private final String latitude;
    private final String longitude;
    private final String uuid;
    private final boolean assigned;
    private final String identification;
    private final String description;
    private final String actionType;
    private final List<String> pickUpPoints;
    private final List<String> checkPoints;
    private final DeliveryPointAdvanced advanced;

    public DeliveryPoint(String latitude, String longitude, String uuid, boolean assigned, String identification,
                         String description, String actionType, List<String> pickUpPoints,
                         List<String> checkPoints, DeliveryPointAdvanced advanced) {
        this.latitude = Objects.requireNonNull(latitude, "latitude");
        this.longitude = Objects.requireNonNull(longitude, "longitude");
        this.uuid = Objects.requireNonNull(uuid, "uuid");
        this.assigned = assigned;
        this.identification = identification;
        this.description = description;
        this.actionType = Objects.requireNonNull(actionType, "actionType");
        this.pickUpPoints = Objects.requireNonNull(pickUpPoints, "pickUpPoints");
        this.checkPoints = Objects.requireNonNull(checkPoints, "checkPoints");
        this.advanced = advanced;
    }

    public String getLatitude() { return latitude; }
    public String getLongitude() { return longitude; }
    public String getUuid() { return uuid; }
    public boolean getAssigned() { return assigned; }
    public String getIdentification() { return identification; }
    public String getDescription() { return description; }
    public String getActionType() { return actionType; }
    public List<String> getPickUpPoints() { return pickUpPoints; }
    public List<String> getCheckPoints() { return checkPoints; }
    public DeliveryPointAdvanced getAdvanced() { return advanced; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DeliveryPoint)) return false;
        DeliveryPoint other = (DeliveryPoint) o;
        return latitude.equals(other.latitude) && longitude.equals(other.longitude) && uuid.equals(other.uuid)
                && assigned == other.assigned && Objects.equals(identification, other.identification)
                && Objects.equals(description, other.description) && actionType.equals(other.actionType)
                && pickUpPoints.equals(other.pickUpPoints) && checkPoints.equals(other.checkPoints)
                && Objects.equals(advanced, other.advanced);
    }

    @Override public int hashCode() {
        int result = latitude.hashCode();
        result = result * 31 + longitude.hashCode();
        result = result * 31 + uuid.hashCode();
        result = result * 31 + Boolean.hashCode(assigned);
        result = result * 31 + identification.hashCode();
        result = result * 31 + description.hashCode();
        result = result * 31 + actionType.hashCode();
        result = result * 31 + pickUpPoints.hashCode();
        result = result * 31 + checkPoints.hashCode();
        return result * 31 + Objects.hashCode(advanced);
    }

    @Override public String toString() {
        return "DeliveryPoint(latitude=" + latitude + ", longitude=" + longitude + ", uuid=" + uuid + ", assigned="
                + assigned + ", identification=" + identification + ", description=" + description
                + ", actionType=" + actionType + ", pickUpPoints=" + pickUpPoints + ", checkPoints=" + checkPoints
                + ", advanced=" + advanced + ")";
    }
}
