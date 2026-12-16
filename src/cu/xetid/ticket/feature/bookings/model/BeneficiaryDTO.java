package cu.xetid.ticket.feature.bookings.model;

import A.y;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedHashMap;
import java.util.Map;
import p072h1.b;
import p086i9.f;
import p086i9.k;
import v1.d;

/* JADX INFO: loaded from: classes.dex */
public final class BeneficiaryDTO implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<BeneficiaryDTO> CREATOR = new Creator();
    private final String address;
    private final Map<String, String> dataAdditional;
    private final String dni;
    private final String email;
    private final String lastName;
    private final String name;
    private final String phone;

    public static final class Creator implements Parcelable.Creator<BeneficiaryDTO> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BeneficiaryDTO createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            k.f(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i = parcel.readInt();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(i);
                for (int i8 = 0; i8 != i; i8++) {
                    linkedHashMap2.put(parcel.readString(), parcel.readString());
                }
                linkedHashMap = linkedHashMap2;
            }
            return new BeneficiaryDTO(string, string2, string3, string4, string5, string6, linkedHashMap);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BeneficiaryDTO[] newArray(int i) {
            return new BeneficiaryDTO[i];
        }
    }

    public BeneficiaryDTO(String str, String str2, String str3, String str4, String str5, String str6, Map<String, String> map) {
        k.f(str, "name");
        k.f(str2, "lastName");
        k.f(str3, "dni");
        this.name = str;
        this.lastName = str2;
        this.dni = str3;
        this.phone = str4;
        this.email = str5;
        this.address = str6;
        this.dataAdditional = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BeneficiaryDTO copy$default(BeneficiaryDTO beneficiaryDTO, String str, String str2, String str3, String str4, String str5, String str6, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = beneficiaryDTO.name;
        }
        if ((i & 2) != 0) {
            str2 = beneficiaryDTO.lastName;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = beneficiaryDTO.dni;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = beneficiaryDTO.phone;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = beneficiaryDTO.email;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = beneficiaryDTO.address;
        }
        String str11 = str6;
        if ((i & 64) != 0) {
            map = beneficiaryDTO.dataAdditional;
        }
        return beneficiaryDTO.copy(str, str7, str8, str9, str10, str11, map);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.lastName;
    }

    public final String component3() {
        return this.dni;
    }

    public final String component4() {
        return this.phone;
    }

    public final String component5() {
        return this.email;
    }

    public final String component6() {
        return this.address;
    }

    public final Map<String, String> component7() {
        return this.dataAdditional;
    }

    public final BeneficiaryDTO copy(String str, String str2, String str3, String str4, String str5, String str6, Map<String, String> map) {
        k.f(str, "name");
        k.f(str2, "lastName");
        k.f(str3, "dni");
        return new BeneficiaryDTO(str, str2, str3, str4, str5, str6, map);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BeneficiaryDTO)) {
            return false;
        }
        BeneficiaryDTO beneficiaryDTO = (BeneficiaryDTO) obj;
        return k.a(this.name, beneficiaryDTO.name) && k.a(this.lastName, beneficiaryDTO.lastName) && k.a(this.dni, beneficiaryDTO.dni) && k.a(this.phone, beneficiaryDTO.phone) && k.a(this.email, beneficiaryDTO.email) && k.a(this.address, beneficiaryDTO.address) && k.a(this.dataAdditional, beneficiaryDTO.dataAdditional);
    }

    public final String getAddress() {
        return this.address;
    }

    public final Map<String, String> getDataAdditional() {
        return this.dataAdditional;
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
        int iS = y.s(this.dni, y.s(this.lastName, this.name.hashCode() * 31, 31), 31);
        String str = this.phone;
        int iHashCode = (iS + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.email;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.address;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, String> map = this.dataAdditional;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        String str = this.name;
        String str2 = this.lastName;
        String str3 = this.dni;
        String str4 = this.phone;
        String str5 = this.email;
        String str6 = this.address;
        Map<String, String> map = this.dataAdditional;
        StringBuilder sbJ = b.J("BeneficiaryDTO(name=", str, ", lastName=", str2, ", dni=");
        d.e(sbJ, str3, ", phone=", str4, ", email=");
        d.e(sbJ, str5, ", address=", str6, ", dataAdditional=");
        sbJ.append(map);
        sbJ.append(")");
        return sbJ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        k.f(parcel, "dest");
        parcel.writeString(this.name);
        parcel.writeString(this.lastName);
        parcel.writeString(this.dni);
        parcel.writeString(this.phone);
        parcel.writeString(this.email);
        parcel.writeString(this.address);
        Map<String, String> map = this.dataAdditional;
        if (map == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
    }

    public /* synthetic */ BeneficiaryDTO(String str, String str2, String str3, String str4, String str5, String str6, Map map, int i, f fVar) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : map);
    }
}
