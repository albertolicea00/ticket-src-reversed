package cu.xetid.ticket.feature.bookings.model;

import A.y;
import R.a;
import V8.w;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import p072h1.b;
import p086i9.f;
import p086i9.k;
import v1.d;

/* JADX INFO: loaded from: classes.dex */
public final class TransportDataAdditional implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<TransportDataAdditional> CREATOR = new Creator();

    @SerializedName("avanzado")
    private final TransportDataAdditionalAdvanced advanced;

    @SerializedName("asignado")
    private final boolean assigned;

    @SerializedName("puntosChequeo")
    private final List<String> checkPoints;

    @SerializedName("puntoRecogida")
    private final List<String> deliveryPoints;

    @SerializedName("descripcion")
    private final String description;

    @SerializedName("fecha_fin")
    private final String endDate;

    @SerializedName("identificacion")
    private final String info;

    @SerializedName("fecha_inicio")
    private final String initialDate;

    @SerializedName("latitud")
    private final String latitude;

    @SerializedName("longitud")
    private final String longitude;

    @SerializedName("progress")
    private final float progress;

    @SerializedName("tipoAccion")
    private final int purposeCode;

    @SerializedName("uuid")
    private final String uuid;

    public static final class Creator implements Parcelable.Creator<TransportDataAdditional> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TransportDataAdditional createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new TransportDataAdditional(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.readFloat(), parcel.readInt() == 0 ? null : TransportDataAdditionalAdvanced.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TransportDataAdditional[] newArray(int i) {
            return new TransportDataAdditional[i];
        }
    }

    public TransportDataAdditional(String str, String str2, String str3, boolean z10, String str4, String str5, int i, String str6, String str7, List<String> list, List<String> list2, float f, TransportDataAdditionalAdvanced transportDataAdditionalAdvanced) {
        k.f(str, "latitude");
        k.f(str2, "longitude");
        k.f(str3, "uuid");
        k.f(str4, "info");
        k.f(str5, "description");
        k.f(list, "deliveryPoints");
        k.f(list2, "checkPoints");
        this.latitude = str;
        this.longitude = str2;
        this.uuid = str3;
        this.assigned = z10;
        this.info = str4;
        this.description = str5;
        this.purposeCode = i;
        this.initialDate = str6;
        this.endDate = str7;
        this.deliveryPoints = list;
        this.checkPoints = list2;
        this.progress = f;
        this.advanced = transportDataAdditionalAdvanced;
    }

    public final String component1() {
        return this.latitude;
    }

    public final List<String> component10() {
        return this.deliveryPoints;
    }

    public final List<String> component11() {
        return this.checkPoints;
    }

    public final float component12() {
        return this.progress;
    }

    public final TransportDataAdditionalAdvanced component13() {
        return this.advanced;
    }

    public final String component2() {
        return this.longitude;
    }

    public final String component3() {
        return this.uuid;
    }

    public final boolean component4() {
        return this.assigned;
    }

    public final String component5() {
        return this.info;
    }

    public final String component6() {
        return this.description;
    }

    public final int component7() {
        return this.purposeCode;
    }

    public final String component8() {
        return this.initialDate;
    }

    public final String component9() {
        return this.endDate;
    }

    public final TransportDataAdditional copy(String str, String str2, String str3, boolean z10, String str4, String str5, int i, String str6, String str7, List<String> list, List<String> list2, float f, TransportDataAdditionalAdvanced transportDataAdditionalAdvanced) {
        k.f(str, "latitude");
        k.f(str2, "longitude");
        k.f(str3, "uuid");
        k.f(str4, "info");
        k.f(str5, "description");
        k.f(list, "deliveryPoints");
        k.f(list2, "checkPoints");
        return new TransportDataAdditional(str, str2, str3, z10, str4, str5, i, str6, str7, list, list2, f, transportDataAdditionalAdvanced);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransportDataAdditional)) {
            return false;
        }
        TransportDataAdditional transportDataAdditional = (TransportDataAdditional) obj;
        return k.a(this.latitude, transportDataAdditional.latitude) && k.a(this.longitude, transportDataAdditional.longitude) && k.a(this.uuid, transportDataAdditional.uuid) && this.assigned == transportDataAdditional.assigned && k.a(this.info, transportDataAdditional.info) && k.a(this.description, transportDataAdditional.description) && this.purposeCode == transportDataAdditional.purposeCode && k.a(this.initialDate, transportDataAdditional.initialDate) && k.a(this.endDate, transportDataAdditional.endDate) && k.a(this.deliveryPoints, transportDataAdditional.deliveryPoints) && k.a(this.checkPoints, transportDataAdditional.checkPoints) && Float.compare(this.progress, transportDataAdditional.progress) == 0 && k.a(this.advanced, transportDataAdditional.advanced);
    }

    public final TransportDataAdditionalAdvanced getAdvanced() {
        return this.advanced;
    }

    public final boolean getAssigned() {
        return this.assigned;
    }

    public final List<String> getCheckPoints() {
        return this.checkPoints;
    }

    public final List<String> getDeliveryPoints() {
        return this.deliveryPoints;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getEndDate() {
        return this.endDate;
    }

    public final String getInfo() {
        return this.info;
    }

    public final String getInitialDate() {
        return this.initialDate;
    }

    public final String getLatitude() {
        return this.latitude;
    }

    public final String getLongitude() {
        return this.longitude;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final int getPurposeCode() {
        return this.purposeCode;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        int iS = (y.s(this.description, y.s(this.info, (y.s(this.uuid, y.s(this.longitude, this.latitude.hashCode() * 31, 31), 31) + (this.assigned ? 1231 : 1237)) * 31, 31), 31) + this.purposeCode) * 31;
        String str = this.initialDate;
        int iHashCode = (iS + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.endDate;
        int iZ = b.z(this.progress, d.a(this.checkPoints, d.a(this.deliveryPoints, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31), 31);
        TransportDataAdditionalAdvanced transportDataAdditionalAdvanced = this.advanced;
        return iZ + (transportDataAdditionalAdvanced != null ? transportDataAdditionalAdvanced.hashCode() : 0);
    }

    public String toString() {
        String str = this.latitude;
        String str2 = this.longitude;
        String str3 = this.uuid;
        boolean z10 = this.assigned;
        String str4 = this.info;
        String str5 = this.description;
        int i = this.purposeCode;
        String str6 = this.initialDate;
        String str7 = this.endDate;
        List<String> list = this.deliveryPoints;
        List<String> list2 = this.checkPoints;
        float f = this.progress;
        TransportDataAdditionalAdvanced transportDataAdditionalAdvanced = this.advanced;
        StringBuilder sbJ = b.J("TransportDataAdditional(latitude=", str, ", longitude=", str2, ", uuid=");
        sbJ.append(str3);
        sbJ.append(", assigned=");
        sbJ.append(z10);
        sbJ.append(", info=");
        d.e(sbJ, str4, ", description=", str5, ", purposeCode=");
        a.s(i, ", initialDate=", str6, ", endDate=", sbJ);
        sbJ.append(str7);
        sbJ.append(", deliveryPoints=");
        sbJ.append(list);
        sbJ.append(", checkPoints=");
        sbJ.append(list2);
        sbJ.append(", progress=");
        sbJ.append(f);
        sbJ.append(", advanced=");
        sbJ.append(transportDataAdditionalAdvanced);
        sbJ.append(")");
        return sbJ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        k.f(parcel, "dest");
        parcel.writeString(this.latitude);
        parcel.writeString(this.longitude);
        parcel.writeString(this.uuid);
        parcel.writeInt(this.assigned ? 1 : 0);
        parcel.writeString(this.info);
        parcel.writeString(this.description);
        parcel.writeInt(this.purposeCode);
        parcel.writeString(this.initialDate);
        parcel.writeString(this.endDate);
        parcel.writeStringList(this.deliveryPoints);
        parcel.writeStringList(this.checkPoints);
        parcel.writeFloat(this.progress);
        TransportDataAdditionalAdvanced transportDataAdditionalAdvanced = this.advanced;
        if (transportDataAdditionalAdvanced == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            transportDataAdditionalAdvanced.writeToParcel(parcel, i);
        }
    }

    public /* synthetic */ TransportDataAdditional(String str, String str2, String str3, boolean z10, String str4, String str5, int i, String str6, String str7, List list, List list2, float f, TransportDataAdditionalAdvanced transportDataAdditionalAdvanced, int i8, f fVar) {
        this(str, str2, str3, (i8 & 8) != 0 ? false : z10, str4, str5, i, (i8 & 128) != 0 ? null : str6, (i8 & 256) != 0 ? null : str7, list, (i8 & 1024) != 0 ? w.f10723d : list2, (i8 & 2048) != 0 ? 0.0f : f, (i8 & 4096) != 0 ? new TransportDataAdditionalAdvanced(null, null, null, null, null, null, 63, null) : transportDataAdditionalAdvanced);
    }
}
