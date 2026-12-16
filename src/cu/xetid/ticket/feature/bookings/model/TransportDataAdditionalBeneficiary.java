package cu.xetid.ticket.feature.bookings.model;

import A.y;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import p072h1.b;
import p086i9.f;
import p086i9.k;
import v1.d;

/* JADX INFO: loaded from: classes.dex */
public final class TransportDataAdditionalBeneficiary implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<TransportDataAdditionalBeneficiary> CREATOR = new Creator();

    @SerializedName("direccion")
    private final String address;

    @SerializedName("ci")
    private final String dni;

    @SerializedName("email")
    private final String email;

    @SerializedName("apellidos")
    private final String lastName;

    @SerializedName("nombre")
    private final String name;

    @SerializedName("telefono")
    private final String phone;

    public static final class Creator implements Parcelable.Creator<TransportDataAdditionalBeneficiary> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TransportDataAdditionalBeneficiary createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new TransportDataAdditionalBeneficiary(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TransportDataAdditionalBeneficiary[] newArray(int i) {
            return new TransportDataAdditionalBeneficiary[i];
        }
    }

    public TransportDataAdditionalBeneficiary() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ TransportDataAdditionalBeneficiary copy$default(TransportDataAdditionalBeneficiary transportDataAdditionalBeneficiary, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transportDataAdditionalBeneficiary.dni;
        }
        if ((i & 2) != 0) {
            str2 = transportDataAdditionalBeneficiary.phone;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = transportDataAdditionalBeneficiary.address;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = transportDataAdditionalBeneficiary.name;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = transportDataAdditionalBeneficiary.lastName;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = transportDataAdditionalBeneficiary.email;
        }
        return transportDataAdditionalBeneficiary.copy(str, str7, str8, str9, str10, str6);
    }

    public final String component1() {
        return this.dni;
    }

    public final String component2() {
        return this.phone;
    }

    public final String component3() {
        return this.address;
    }

    public final String component4() {
        return this.name;
    }

    public final String component5() {
        return this.lastName;
    }

    public final String component6() {
        return this.email;
    }

    public final TransportDataAdditionalBeneficiary copy(String str, String str2, String str3, String str4, String str5, String str6) {
        k.f(str, "dni");
        k.f(str2, "phone");
        k.f(str3, "address");
        k.f(str4, "name");
        k.f(str5, "lastName");
        k.f(str6, "email");
        return new TransportDataAdditionalBeneficiary(str, str2, str3, str4, str5, str6);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransportDataAdditionalBeneficiary)) {
            return false;
        }
        TransportDataAdditionalBeneficiary transportDataAdditionalBeneficiary = (TransportDataAdditionalBeneficiary) obj;
        return k.a(this.dni, transportDataAdditionalBeneficiary.dni) && k.a(this.phone, transportDataAdditionalBeneficiary.phone) && k.a(this.address, transportDataAdditionalBeneficiary.address) && k.a(this.name, transportDataAdditionalBeneficiary.name) && k.a(this.lastName, transportDataAdditionalBeneficiary.lastName) && k.a(this.email, transportDataAdditionalBeneficiary.email);
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getDni() {
        return this.dni;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPhone() {
        return this.phone;
    }

    public int hashCode() {
        return this.email.hashCode() + y.s(this.lastName, y.s(this.name, y.s(this.address, y.s(this.phone, this.dni.hashCode() * 31, 31), 31), 31), 31);
    }

    public String toString() {
        String str = this.dni;
        String str2 = this.phone;
        String str3 = this.address;
        String str4 = this.name;
        String str5 = this.lastName;
        String str6 = this.email;
        StringBuilder sbJ = b.J("TransportDataAdditionalBeneficiary(dni=", str, ", phone=", str2, ", address=");
        d.e(sbJ, str3, ", name=", str4, ", lastName=");
        return y.x(sbJ, str5, ", email=", str6, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        k.f(parcel, "dest");
        parcel.writeString(this.dni);
        parcel.writeString(this.phone);
        parcel.writeString(this.address);
        parcel.writeString(this.name);
        parcel.writeString(this.lastName);
        parcel.writeString(this.email);
    }

    public TransportDataAdditionalBeneficiary(String str, String str2, String str3, String str4, String str5, String str6) {
        k.f(str, "dni");
        k.f(str2, "phone");
        k.f(str3, "address");
        k.f(str4, "name");
        k.f(str5, "lastName");
        k.f(str6, "email");
        this.dni = str;
        this.phone = str2;
        this.address = str3;
        this.name = str4;
        this.lastName = str5;
        this.email = str6;
    }

    public /* synthetic */ TransportDataAdditionalBeneficiary(String str, String str2, String str3, String str4, String str5, String str6, int i, f fVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6);
    }
}
