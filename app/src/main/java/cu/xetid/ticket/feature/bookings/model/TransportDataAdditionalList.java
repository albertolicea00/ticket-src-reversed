package cu.xetid.ticket.feature.bookings.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Kotlin data class with companion dataFromJson (Companion object flattened to a static method). */
public final class TransportDataAdditionalList implements Parcelable {
    public static final Parcelable.Creator<TransportDataAdditionalList> CREATOR =
            new Parcelable.Creator<TransportDataAdditionalList>() {
        @Override public TransportDataAdditionalList createFromParcel(Parcel in) {
            int size = in.readInt();
            List<TransportDataAdditional> data = new ArrayList<>(size);
            for (int i = 0; i != size; i++) data.add(TransportDataAdditional.CREATOR.createFromParcel(in));
            return new TransportDataAdditionalList(data);
        }
        @Override public TransportDataAdditionalList[] newArray(int size) { return new TransportDataAdditionalList[size]; }
    };

    @SerializedName("coordenadas")
    private final List<TransportDataAdditional> data;

    public TransportDataAdditionalList(List<TransportDataAdditional> data) {
        this.data = Objects.requireNonNull(data, "data");
    }

    /** Parses a JSON array of {@link TransportDataAdditional}; Gson's result is checked as "fromJson(...)". */
    public static TransportDataAdditionalList dataFromJson(String json) {
        List<TransportDataAdditional> list = new Gson().fromJson(json,
                new TypeToken<List<? extends TransportDataAdditional>>() { }.getType());
        return new TransportDataAdditionalList(Objects.requireNonNull(list, "fromJson(...)"));
    }

    public List<TransportDataAdditional> getData() { return data; }

    public TransportDataAdditionalList copy(List<TransportDataAdditional> data) { return new TransportDataAdditionalList(data); }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        return o instanceof TransportDataAdditionalList && data.equals(((TransportDataAdditionalList) o).data);
    }

    @Override public int hashCode() { return data.hashCode(); }

    @Override public String toString() { return "TransportDataAdditionalList(data=" + data + ")"; }

    @Override public int describeContents() { return 0; }

    @Override public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(data.size());
        for (TransportDataAdditional item : data) item.writeToParcel(dest, flags);
    }
}
