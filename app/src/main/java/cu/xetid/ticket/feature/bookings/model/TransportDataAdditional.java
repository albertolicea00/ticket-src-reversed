package cu.xetid.ticket.feature.bookings.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

/**
 * Kotlin data class; defaults: assigned = false, initialDate = null, endDate = null, checkPoints = emptyList(),
 * progress = 0f, advanced = new TransportDataAdditionalAdvanced().
 */
public final class TransportDataAdditional implements Parcelable {
    public static final Parcelable.Creator<TransportDataAdditional> CREATOR = new Parcelable.Creator<TransportDataAdditional>() {
        @Override public TransportDataAdditional createFromParcel(Parcel in) {
            return new TransportDataAdditional(in.readString(), in.readString(), in.readString(), in.readInt() != 0,
                    in.readString(), in.readString(), in.readInt(), in.readString(), in.readString(),
                    in.createStringArrayList(), in.createStringArrayList(), in.readFloat(),
                    in.readInt() == 0 ? null : TransportDataAdditionalAdvanced.CREATOR.createFromParcel(in));
        }
        @Override public TransportDataAdditional[] newArray(int size) { return new TransportDataAdditional[size]; }
    };

    @SerializedName("latitud")
    private final String latitude;
    @SerializedName("longitud")
    private final String longitude;
    @SerializedName("uuid")
    private final String uuid;
    @SerializedName("asignado")
    private final boolean assigned;
    @SerializedName("identificacion")
    private final String info;
    @SerializedName("descripcion")
    private final String description;
    @SerializedName("tipoAccion")
    private final int purposeCode;
    @SerializedName("fecha_inicio")
    private final String initialDate;
    @SerializedName("fecha_fin")
    private final String endDate;
    @SerializedName("puntoRecogida")
    private final List<String> deliveryPoints;
    @SerializedName("puntosChequeo")
    private final List<String> checkPoints;
    @SerializedName("progress")
    private final float progress;
    @SerializedName("avanzado")
    private final TransportDataAdditionalAdvanced advanced;

    public TransportDataAdditional(String latitude, String longitude, String uuid, boolean assigned, String info,
                                   String description, int purposeCode, String initialDate, String endDate,
                                   List<String> deliveryPoints, List<String> checkPoints, float progress,
                                   TransportDataAdditionalAdvanced advanced) {
        this.latitude = Objects.requireNonNull(latitude, "latitude");
        this.longitude = Objects.requireNonNull(longitude, "longitude");
        this.uuid = Objects.requireNonNull(uuid, "uuid");
        this.assigned = assigned;
        this.info = Objects.requireNonNull(info, "info");
        this.description = Objects.requireNonNull(description, "description");
        this.purposeCode = purposeCode;
        this.initialDate = initialDate;
        this.endDate = endDate;
        this.deliveryPoints = Objects.requireNonNull(deliveryPoints, "deliveryPoints");
        this.checkPoints = Objects.requireNonNull(checkPoints, "checkPoints");
        this.progress = progress;
        this.advanced = advanced;
    }

    public String getLatitude() { return latitude; }
    public String getLongitude() { return longitude; }
    public String getUuid() { return uuid; }
    public boolean getAssigned() { return assigned; }
    public String getInfo() { return info; }
    public String getDescription() { return description; }
    public int getPurposeCode() { return purposeCode; }
    public String getInitialDate() { return initialDate; }
    public String getEndDate() { return endDate; }
    public List<String> getDeliveryPoints() { return deliveryPoints; }
    public List<String> getCheckPoints() { return checkPoints; }
    public float getProgress() { return progress; }
    public TransportDataAdditionalAdvanced getAdvanced() { return advanced; }

    public TransportDataAdditional copy(String latitude, String longitude, String uuid, boolean assigned, String info,
                                        String description, int purposeCode, String initialDate, String endDate,
                                        List<String> deliveryPoints, List<String> checkPoints, float progress,
                                        TransportDataAdditionalAdvanced advanced) {
        return new TransportDataAdditional(latitude, longitude, uuid, assigned, info, description, purposeCode,
                initialDate, endDate, deliveryPoints, checkPoints, progress, advanced);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TransportDataAdditional)) return false;
        TransportDataAdditional other = (TransportDataAdditional) o;
        return latitude.equals(other.latitude) && longitude.equals(other.longitude) && uuid.equals(other.uuid)
                && assigned == other.assigned && info.equals(other.info) && description.equals(other.description)
                && purposeCode == other.purposeCode && Objects.equals(initialDate, other.initialDate)
                && Objects.equals(endDate, other.endDate) && deliveryPoints.equals(other.deliveryPoints)
                && checkPoints.equals(other.checkPoints) && Float.compare(progress, other.progress) == 0
                && Objects.equals(advanced, other.advanced);
    }

    @Override public int hashCode() {
        int result = latitude.hashCode();
        result = result * 31 + longitude.hashCode();
        result = result * 31 + uuid.hashCode();
        result = result * 31 + Boolean.hashCode(assigned);
        result = result * 31 + info.hashCode();
        result = result * 31 + description.hashCode();
        result = result * 31 + purposeCode;
        result = result * 31 + Objects.hashCode(initialDate);
        result = result * 31 + Objects.hashCode(endDate);
        result = result * 31 + deliveryPoints.hashCode();
        result = result * 31 + checkPoints.hashCode();
        result = result * 31 + Float.hashCode(progress);
        return result * 31 + Objects.hashCode(advanced);
    }

    @Override public String toString() {
        return "TransportDataAdditional(latitude=" + latitude + ", longitude=" + longitude + ", uuid=" + uuid
                + ", assigned=" + assigned + ", info=" + info + ", description=" + description
                + ", purposeCode=" + purposeCode + ", initialDate=" + initialDate + ", endDate=" + endDate
                + ", deliveryPoints=" + deliveryPoints + ", checkPoints=" + checkPoints + ", progress=" + progress
                + ", advanced=" + advanced + ")";
    }

    @Override public int describeContents() { return 0; }

    @Override public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(latitude);
        dest.writeString(longitude);
        dest.writeString(uuid);
        dest.writeInt(assigned ? 1 : 0);
        dest.writeString(info);
        dest.writeString(description);
        dest.writeInt(purposeCode);
        dest.writeString(initialDate);
        dest.writeString(endDate);
        dest.writeStringList(deliveryPoints);
        dest.writeStringList(checkPoints);
        dest.writeFloat(progress);
        if (advanced == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            advanced.writeToParcel(dest, flags);
        }
    }
}
