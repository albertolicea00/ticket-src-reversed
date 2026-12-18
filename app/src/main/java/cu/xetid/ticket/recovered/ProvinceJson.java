package cu.xetid.ticket.recovered;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/**
 * Recovered from obfuscated {@code q6.e}. Low confidence name: the class has no toString(); it is named after
 * ProvinceJsonWrapper, by analogy with MunicipalityJsonWrapper and MunicipalityJson. The APK has no
 * equals(), hashCode() or toString(), so none are added. CREATOR is the shared creator {@code p4.h(7)}.
 */
public final class ProvinceJson implements Parcelable {
    public static final Parcelable.Creator<ProvinceJson> CREATOR = new Parcelable.Creator<ProvinceJson>() {
        @Override public ProvinceJson createFromParcel(Parcel in) {
            int id = in.readInt();
            return new ProvinceJson(id, in.readString());
        }
        @Override public ProvinceJson[] newArray(int size) { return new ProvinceJson[size]; }
    };

    @SerializedName("id")
    private final int id;
    @SerializedName("name")
    private final String name;

    public ProvinceJson(int id, String name) {
        this.id = id;
        this.name = Objects.requireNonNull(name, "name");
    }

    public int getId() { return id; }
    public String getName() { return name; }

    @Override public int describeContents() { return 0; }

    @Override public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(name);
    }
}
