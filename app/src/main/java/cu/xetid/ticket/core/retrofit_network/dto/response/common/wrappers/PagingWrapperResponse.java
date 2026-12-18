package cu.xetid.ticket.core.retrofit_network.dto.response.common.wrappers;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class PagingWrapperResponse<T extends Parcelable> implements Parcelable {
    public static final Parcelable.Creator<PagingWrapperResponse<?>> CREATOR = new Parcelable.Creator<PagingWrapperResponse<?>>() {
        @Override public PagingWrapperResponse<?> createFromParcel(Parcel in) {
            int size = in.readInt();
            List<Parcelable> data = new ArrayList<>(size);
            for (int i = 0; i != size; i++) data.add(in.readParcelable(PagingWrapperResponse.class.getClassLoader()));
            return new PagingWrapperResponse<>(data, MetaDTO.CREATOR.createFromParcel(in));
        }
        @Override public PagingWrapperResponse<?>[] newArray(int size) { return new PagingWrapperResponse<?>[size]; }
    };

    @SerializedName("data")
    private final List<T> data;
    @SerializedName("meta")
    private final MetaDTO meta;

    @SuppressWarnings("unchecked")
    public PagingWrapperResponse(List<? extends T> data, MetaDTO meta) {
        this.data = (List<T>) Objects.requireNonNull(data, "data");
        this.meta = Objects.requireNonNull(meta, "meta");
    }

    public List<T> getData() { return data; }
    public MetaDTO getMeta() { return meta; }

    public PagingWrapperResponse<T> copy(List<? extends T> data, MetaDTO meta) { return new PagingWrapperResponse<>(data, meta); }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PagingWrapperResponse)) return false;
        PagingWrapperResponse<?> other = (PagingWrapperResponse<?>) o;
        return data.equals(other.data) && meta.equals(other.meta);
    }

    @Override public int hashCode() { return data.hashCode() * 31 + meta.hashCode(); }

    @Override public String toString() { return "PagingWrapperResponse(data=" + data + ", meta=" + meta + ")"; }

    @Override public int describeContents() { return 0; }

    @Override public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(data.size());
        for (T item : data) dest.writeParcelable(item, flags);
        meta.writeToParcel(dest, flags);
    }
}
