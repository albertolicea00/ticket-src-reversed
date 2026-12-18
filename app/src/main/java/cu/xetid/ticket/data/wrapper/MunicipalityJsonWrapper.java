package cu.xetid.ticket.data.wrapper;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import cu.xetid.ticket.recovered.MunicipalityJson;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Kotlin data class wrapping a municipality JSON list. Parcel: size, then each item. */
public final class MunicipalityJsonWrapper implements Parcelable {
    public static final Parcelable.Creator<MunicipalityJsonWrapper> CREATOR =
            new Parcelable.Creator<MunicipalityJsonWrapper>() {
        @Override public MunicipalityJsonWrapper createFromParcel(Parcel in) {
            int size = in.readInt();
            ArrayList<MunicipalityJson> data = new ArrayList<>(size);
            for (int i = 0; i != size; i++) data.add(MunicipalityJson.CREATOR.createFromParcel(in));
            return new MunicipalityJsonWrapper(data);
        }
        @Override public MunicipalityJsonWrapper[] newArray(int size) { return new MunicipalityJsonWrapper[size]; }
    };

    @SerializedName("data")
    private final List<MunicipalityJson> data;

    public MunicipalityJsonWrapper(List<MunicipalityJson> data) { this.data = Objects.requireNonNull(data, "data"); }

    public List<MunicipalityJson> getData() { return data; }

    public MunicipalityJsonWrapper copy(List<MunicipalityJson> data) { return new MunicipalityJsonWrapper(data); }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        return o instanceof MunicipalityJsonWrapper && data.equals(((MunicipalityJsonWrapper) o).data);
    }

    @Override public int hashCode() { return data.hashCode(); }

    @Override public String toString() { return "MunicipalityJsonWrapper(data=" + data + ")"; }

    @Override public int describeContents() { return 0; }

    @Override public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(data.size());
        for (MunicipalityJson item : data) item.writeToParcel(dest, flags);
    }
}
