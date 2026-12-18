package cu.xetid.ticket.data.wrapper;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import cu.xetid.ticket.recovered.ProvinceJson;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Kotlin data class wrapping a province JSON list. Parcel: size, then each item. */
public final class ProvinceJsonWrapper implements Parcelable {
    public static final Parcelable.Creator<ProvinceJsonWrapper> CREATOR =
            new Parcelable.Creator<ProvinceJsonWrapper>() {
        @Override public ProvinceJsonWrapper createFromParcel(Parcel in) {
            int size = in.readInt();
            ArrayList<ProvinceJson> data = new ArrayList<>(size);
            for (int i = 0; i != size; i++) data.add(ProvinceJson.CREATOR.createFromParcel(in));
            return new ProvinceJsonWrapper(data);
        }
        @Override public ProvinceJsonWrapper[] newArray(int size) { return new ProvinceJsonWrapper[size]; }
    };

    @SerializedName("data")
    private final List<ProvinceJson> data;

    public ProvinceJsonWrapper(List<ProvinceJson> data) { this.data = Objects.requireNonNull(data, "data"); }

    public List<ProvinceJson> getData() { return data; }

    public ProvinceJsonWrapper copy(List<ProvinceJson> data) { return new ProvinceJsonWrapper(data); }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        return o instanceof ProvinceJsonWrapper && data.equals(((ProvinceJsonWrapper) o).data);
    }

    @Override public int hashCode() { return data.hashCode(); }

    @Override public String toString() { return "ProvinceJsonWrapper(data=" + data + ")"; }

    @Override public int describeContents() { return 0; }

    @Override public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(data.size());
        for (ProvinceJson item : data) item.writeToParcel(dest, flags);
    }
}
