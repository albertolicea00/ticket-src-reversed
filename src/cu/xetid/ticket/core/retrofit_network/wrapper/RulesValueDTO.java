package cu.xetid.ticket.core.retrofit_network.wrapper;

import A.y;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import p072h1.b;
import p086i9.f;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public final class RulesValueDTO implements Parcelable {

    @SerializedName("from")
    private final String dateFrom;

    @SerializedName("to")
    private final String dateTo;

    @SerializedName("cantidad")
    private final String quantity;

    @SerializedName("rango")
    private final String range;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<RulesValueDTO> CREATOR = new Creator();

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final RulesValueDTO rulesValuesFormJson(String str) {
            k.f(str, "<this>");
            Object objFromJson = new Gson().fromJson(str, (Class<Object>) RulesValueDTO.class);
            k.e(objFromJson, "fromJson(...)");
            return (RulesValueDTO) objFromJson;
        }

        private Companion() {
        }
    }

    public static final class Creator implements Parcelable.Creator<RulesValueDTO> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RulesValueDTO createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new RulesValueDTO(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RulesValueDTO[] newArray(int i) {
            return new RulesValueDTO[i];
        }
    }

    public RulesValueDTO() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ RulesValueDTO copy$default(RulesValueDTO rulesValueDTO, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = rulesValueDTO.quantity;
        }
        if ((i & 2) != 0) {
            str2 = rulesValueDTO.range;
        }
        if ((i & 4) != 0) {
            str3 = rulesValueDTO.dateFrom;
        }
        if ((i & 8) != 0) {
            str4 = rulesValueDTO.dateTo;
        }
        return rulesValueDTO.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.quantity;
    }

    public final String component2() {
        return this.range;
    }

    public final String component3() {
        return this.dateFrom;
    }

    public final String component4() {
        return this.dateTo;
    }

    public final RulesValueDTO copy(String str, String str2, String str3, String str4) {
        return new RulesValueDTO(str, str2, str3, str4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RulesValueDTO)) {
            return false;
        }
        RulesValueDTO rulesValueDTO = (RulesValueDTO) obj;
        return k.a(this.quantity, rulesValueDTO.quantity) && k.a(this.range, rulesValueDTO.range) && k.a(this.dateFrom, rulesValueDTO.dateFrom) && k.a(this.dateTo, rulesValueDTO.dateTo);
    }

    public final String getDateFrom() {
        return this.dateFrom;
    }

    public final String getDateTo() {
        return this.dateTo;
    }

    public final String getQuantity() {
        return this.quantity;
    }

    public final String getRange() {
        return this.range;
    }

    public int hashCode() {
        String str = this.quantity;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.range;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.dateFrom;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dateTo;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        String str = this.quantity;
        String str2 = this.range;
        return y.x(b.J("RulesValueDTO(quantity=", str, ", range=", str2, ", dateFrom="), this.dateFrom, ", dateTo=", this.dateTo, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        k.f(parcel, "dest");
        parcel.writeString(this.quantity);
        parcel.writeString(this.range);
        parcel.writeString(this.dateFrom);
        parcel.writeString(this.dateTo);
    }

    public RulesValueDTO(String str, String str2, String str3, String str4) {
        this.quantity = str;
        this.range = str2;
        this.dateFrom = str3;
        this.dateTo = str4;
    }

    public /* synthetic */ RulesValueDTO(String str, String str2, String str3, String str4, int i, f fVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }
}
