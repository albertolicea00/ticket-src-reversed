package cu.xetid.ticket.core.retrofit_network.dto.response.common.wrappers;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class ListWrapperResponse<T extends Parcelable> implements Parcelable {
    public static final Parcelable.Creator<ListWrapperResponse<?>> CREATOR = new Parcelable.Creator<ListWrapperResponse<?>>() {
        @Override public ListWrapperResponse<?> createFromParcel(Parcel in) {
            int size = in.readInt();
            List<Parcelable> data = new ArrayList<>(size);
            for (int i = 0; i != size; i++) data.add(in.readParcelable(ListWrapperResponse.class.getClassLoader()));
            return new ListWrapperResponse<>(data);
        }
        @Override public ListWrapperResponse<?>[] newArray(int size) { return new ListWrapperResponse<?>[size]; }
    };

    @SerializedName("data")
    private final List<T> data;

    @SuppressWarnings("unchecked")
    public ListWrapperResponse(List<? extends T> data) { this.data = (List<T>) Objects.requireNonNull(data, "data"); }

    public List<T> getData() { return data; }

    public ListWrapperResponse<T> copy(List<? extends T> data) { return new ListWrapperResponse<>(data); }

    @Override public boolean equals(Object o) { return this == o || (o instanceof ListWrapperResponse && data.equals(((ListWrapperResponse<?>) o).data)); }
    @Override public int hashCode() { return data.hashCode(); }
    @Override public String toString() { return "ListWrapperResponse(data=" + data + ")"; }

    @Override public int describeContents() { return 0; }

    @Override public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(data.size());
        for (T item : data) dest.writeParcelable(item, flags);
    }
}
