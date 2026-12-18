package cu.xetid.ticket.core.retrofit_network.dto.response.common.wrappers;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public final class ModelInfoWrapperResponse<T extends Parcelable> implements Parcelable {
    public static final Parcelable.Creator<ModelInfoWrapperResponse<?>> CREATOR = new Parcelable.Creator<ModelInfoWrapperResponse<?>>() {
        @Override public ModelInfoWrapperResponse<?> createFromParcel(Parcel in) {
            InfoDTO info = InfoDTO.CREATOR.createFromParcel(in);
            Parcelable data = in.readParcelable(ModelInfoWrapperResponse.class.getClassLoader());
            return new ModelInfoWrapperResponse<>(info, data);
        }
        @Override public ModelInfoWrapperResponse<?>[] newArray(int size) { return new ModelInfoWrapperResponse<?>[size]; }
    };

    @SerializedName("info")
    private final InfoDTO info;
    @SerializedName("data")
    private final T data;

    public ModelInfoWrapperResponse(InfoDTO info, T data) {
        this.info = Objects.requireNonNull(info, "info");
        this.data = Objects.requireNonNull(data, "data");
    }

    public InfoDTO getInfo() { return info; }
    public T getData() { return data; }

    public ModelInfoWrapperResponse<T> copy(InfoDTO info, T data) { return new ModelInfoWrapperResponse<>(info, data); }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ModelInfoWrapperResponse)) return false;
        ModelInfoWrapperResponse<?> other = (ModelInfoWrapperResponse<?>) o;
        return info.equals(other.info) && data.equals(other.data);
    }

    @Override public int hashCode() { return info.hashCode() * 31 + data.hashCode(); }

    @Override public String toString() { return "ModelInfoWrapperResponse(info=" + info + ", data=" + data + ")"; }

    @Override public int describeContents() { return 0; }

    @Override public void writeToParcel(Parcel dest, int flags) {
        info.writeToParcel(dest, flags);
        dest.writeParcelable(data, flags);
    }
}
