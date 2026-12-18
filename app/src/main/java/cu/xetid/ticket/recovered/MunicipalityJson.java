package cu.xetid.ticket.recovered;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * Recovered from obfuscated {@code q6.b}; name from toString(). CREATOR is the shared creator {@code p4.h(4)};
 * smali reads int, int, String (JADX shows the reordered constructor call). Parcel order: id, provinceId, name.
 */
public final class MunicipalityJson implements Parcelable {
    public static final Parcelable.Creator<MunicipalityJson> CREATOR = new Parcelable.Creator<MunicipalityJson>() {
        @Override public MunicipalityJson createFromParcel(Parcel in) {
            int id = in.readInt();
            int provinceId = in.readInt();
            return new MunicipalityJson(id, provinceId, in.readString());
        }
        @Override public MunicipalityJson[] newArray(int size) { return new MunicipalityJson[size]; }
    };

    @SerializedName("id")
    private final int id;
    @SerializedName("province_id")
    private final int provinceId;
    @SerializedName("name")
    private final String name;

    /** Bytecode constructor order is (String name, int id, int provinceId); toString() order is used here. */
    public MunicipalityJson(int id, int provinceId, String name) {
        this.id = id;
        this.provinceId = provinceId;
        this.name = Objects.requireNonNull(name, "name");
    }

    public int getId() { return id; }
    public int getProvinceId() { return provinceId; }
    public String getName() { return name; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MunicipalityJson)) return false;
        MunicipalityJson other = (MunicipalityJson) o;
        return id == other.id && provinceId == other.provinceId && name.equals(other.name);
    }

    @Override public int hashCode() { return (id * 31 + provinceId) * 31 + name.hashCode(); }

    @Override public String toString() {
        return "MunicipalityJson(id=" + id + ", provinceId=" + provinceId + ", name=" + name + ")";
    }

    @Override public int describeContents() { return 0; }

    @Override public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeInt(provinceId);
        dest.writeString(name);
    }
}
