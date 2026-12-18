package cu.xetid.ticket.recovered;

import java.util.List;
import java.util.Objects;

/**
 * Recovered from obfuscated {@code Y4.u}; name from toString(). R8 stripped generic signatures; the element type
 * comes from the mapper in {@code u7.b}, which builds {@code Y4.D} items. The APK has no null check on products.
 */
public final class TransportConduceData {
    private final int idWorkRequest;
    private final int idWork;
    private final String uuidDelivery;
    private final String uuidPickUp;
    private final String trackingCode;
    private final int packageNumber;
    private final List<TransportProductConduce> products;

    public TransportConduceData(int idWorkRequest, int idWork, String uuidDelivery, String uuidPickUp,
                                String trackingCode, int packageNumber, List<TransportProductConduce> products) {
        this.idWorkRequest = idWorkRequest;
        this.idWork = idWork;
        this.uuidDelivery = Objects.requireNonNull(uuidDelivery, "uuidDelivery");
        this.uuidPickUp = Objects.requireNonNull(uuidPickUp, "uuidPickUp");
        this.trackingCode = Objects.requireNonNull(trackingCode, "trackingCode");
        this.packageNumber = packageNumber;
        this.products = products;
    }

    public int getIdWorkRequest() { return idWorkRequest; }
    public int getIdWork() { return idWork; }
    public String getUuidDelivery() { return uuidDelivery; }
    public String getUuidPickUp() { return uuidPickUp; }
    public String getTrackingCode() { return trackingCode; }
    public int getPackageNumber() { return packageNumber; }
    public List<TransportProductConduce> getProducts() { return products; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TransportConduceData)) return false;
        TransportConduceData other = (TransportConduceData) o;
        return idWorkRequest == other.idWorkRequest && idWork == other.idWork
                && uuidDelivery.equals(other.uuidDelivery) && uuidPickUp.equals(other.uuidPickUp)
                && trackingCode.equals(other.trackingCode) && packageNumber == other.packageNumber
                && products.equals(other.products);
    }

    @Override public int hashCode() {
        int result = idWorkRequest;
        result = result * 31 + idWork;
        result = result * 31 + uuidDelivery.hashCode();
        result = result * 31 + uuidPickUp.hashCode();
        result = result * 31 + trackingCode.hashCode();
        result = result * 31 + packageNumber;
        return result * 31 + products.hashCode();
    }

    @Override public String toString() {
        return "TransportConduceData(idWorkRequest=" + idWorkRequest + ", idWork=" + idWork + ", uuidDelivery="
                + uuidDelivery + ", uuidPickUp=" + uuidPickUp + ", trackingCode=" + trackingCode
                + ", packageNumber=" + packageNumber + ", products=" + products + ")";
    }
}
