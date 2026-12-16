package cu.xetid.ticket.feature.bookings.model;

import A.y;
import V8.w;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p072h1.b;
import p086i9.f;
import p086i9.k;
import v1.d;

/* JADX INFO: loaded from: classes.dex */
public final class TransportDataAdditionalAdvanced implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<TransportDataAdditionalAdvanced> CREATOR = new Creator();

    @SerializedName("beneficiarios")
    private final List<TransportDataAdditionalBeneficiary> beneficiaries;

    @SerializedName("ancho")
    private final String broad;

    @SerializedName("largo")
    private final String largo;

    @SerializedName("embalaje")
    private final String packaging;

    @SerializedName("peso")
    private final String peso;

    @SerializedName("altura")
    private final String tallness;

    public static final class Creator implements Parcelable.Creator<TransportDataAdditionalAdvanced> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TransportDataAdditionalAdvanced createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            int iR = 0;
            while (iR != i) {
                iR = y.r(TransportDataAdditionalBeneficiary.CREATOR, parcel, arrayList, iR, 1);
            }
            return new TransportDataAdditionalAdvanced(string, string2, string3, string4, string5, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TransportDataAdditionalAdvanced[] newArray(int i) {
            return new TransportDataAdditionalAdvanced[i];
        }
    }

    public TransportDataAdditionalAdvanced() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TransportDataAdditionalAdvanced copy$default(TransportDataAdditionalAdvanced transportDataAdditionalAdvanced, String str, String str2, String str3, String str4, String str5, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transportDataAdditionalAdvanced.packaging;
        }
        if ((i & 2) != 0) {
            str2 = transportDataAdditionalAdvanced.peso;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = transportDataAdditionalAdvanced.largo;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = transportDataAdditionalAdvanced.broad;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = transportDataAdditionalAdvanced.tallness;
        }
        String str9 = str5;
        if ((i & 32) != 0) {
            list = transportDataAdditionalAdvanced.beneficiaries;
        }
        return transportDataAdditionalAdvanced.copy(str, str6, str7, str8, str9, list);
    }

    public final String component1() {
        return this.packaging;
    }

    public final String component2() {
        return this.peso;
    }

    public final String component3() {
        return this.largo;
    }

    public final String component4() {
        return this.broad;
    }

    public final String component5() {
        return this.tallness;
    }

    public final List<TransportDataAdditionalBeneficiary> component6() {
        return this.beneficiaries;
    }

    public final TransportDataAdditionalAdvanced copy(String str, String str2, String str3, String str4, String str5, List<TransportDataAdditionalBeneficiary> list) {
        k.f(list, "beneficiaries");
        return new TransportDataAdditionalAdvanced(str, str2, str3, str4, str5, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransportDataAdditionalAdvanced)) {
            return false;
        }
        TransportDataAdditionalAdvanced transportDataAdditionalAdvanced = (TransportDataAdditionalAdvanced) obj;
        return k.a(this.packaging, transportDataAdditionalAdvanced.packaging) && k.a(this.peso, transportDataAdditionalAdvanced.peso) && k.a(this.largo, transportDataAdditionalAdvanced.largo) && k.a(this.broad, transportDataAdditionalAdvanced.broad) && k.a(this.tallness, transportDataAdditionalAdvanced.tallness) && k.a(this.beneficiaries, transportDataAdditionalAdvanced.beneficiaries);
    }

    public final List<TransportDataAdditionalBeneficiary> getBeneficiaries() {
        return this.beneficiaries;
    }

    public final String getBroad() {
        return this.broad;
    }

    public final String getLargo() {
        return this.largo;
    }

    public final String getPackaging() {
        return this.packaging;
    }

    public final String getPeso() {
        return this.peso;
    }

    public final String getTallness() {
        return this.tallness;
    }

    public int hashCode() {
        String str = this.packaging;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.peso;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.largo;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.broad;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tallness;
        return this.beneficiaries.hashCode() + ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.packaging;
        String str2 = this.peso;
        String str3 = this.largo;
        String str4 = this.broad;
        String str5 = this.tallness;
        List<TransportDataAdditionalBeneficiary> list = this.beneficiaries;
        StringBuilder sbJ = b.J("TransportDataAdditionalAdvanced(packaging=", str, ", peso=", str2, ", largo=");
        d.e(sbJ, str3, ", broad=", str4, ", tallness=");
        sbJ.append(str5);
        sbJ.append(", beneficiaries=");
        sbJ.append(list);
        sbJ.append(")");
        return sbJ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        k.f(parcel, "dest");
        parcel.writeString(this.packaging);
        parcel.writeString(this.peso);
        parcel.writeString(this.largo);
        parcel.writeString(this.broad);
        parcel.writeString(this.tallness);
        Iterator itZ = y.z(this.beneficiaries, parcel);
        while (itZ.hasNext()) {
            ((TransportDataAdditionalBeneficiary) itZ.next()).writeToParcel(parcel, i);
        }
    }

    public TransportDataAdditionalAdvanced(String str, String str2, String str3, String str4, String str5, List<TransportDataAdditionalBeneficiary> list) {
        k.f(list, "beneficiaries");
        this.packaging = str;
        this.peso = str2;
        this.largo = str3;
        this.broad = str4;
        this.tallness = str5;
        this.beneficiaries = list;
    }

    public /* synthetic */ TransportDataAdditionalAdvanced(String str, String str2, String str3, String str4, String str5, List list, int i, f fVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) == 0 ? str5 : "", (i & 32) != 0 ? w.f10723d : list);
    }
}
