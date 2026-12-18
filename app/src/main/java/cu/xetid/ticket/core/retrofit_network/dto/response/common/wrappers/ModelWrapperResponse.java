package cu.xetid.ticket.core.retrofit_network.dto.response.common.wrappers;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public final class ModelWrapperResponse<T extends Parcelable> implements Parcelable {
    public static final Parcelable.Creator<ModelWrapperResponse<?>> CREATOR = new Parcelable.Creator<ModelWrapperResponse<?>>() {
        @Override public ModelWrapperResponse<?> createFromParcel(Parcel in) {
            Parcelable data = in.readParcelable(ModelWrapperResponse.class.getClassLoader());
            return new ModelWrapperResponse<>(data);
        }
        @Override public ModelWrapperResponse<?>[] newArray(int size) { return new ModelWrapperResponse<?>[size]; }
    };

    @SerializedName("data")
    private final T data;

    public ModelWrapperResponse(T data) { this.data = Objects.requireNonNull(data, "data"); }

    public T getData() { return data; }

    public ModelWrapperResponse<T> copy(T data) { return new ModelWrapperResponse<>(data); }

    @Override public boolean equals(Object o) { return this == o || (o instanceof ModelWrapperResponse && data.equals(((ModelWrapperResponse<?>) o).data)); }
    @Override public int hashCode() { return data.hashCode(); }
    @Override public String toString() { return "ModelWrapperResponse(data=" + data + ")"; }

    @Override public int describeContents() { return 0; }
    @Override public void writeToParcel(Parcel dest, int flags) { dest.writeParcelable(data, flags); }
}
