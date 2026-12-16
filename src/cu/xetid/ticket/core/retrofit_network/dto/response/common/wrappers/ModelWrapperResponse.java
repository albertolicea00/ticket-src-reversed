package cu.xetid.ticket.core.retrofit_network.dto.response.common.wrappers;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public final class ModelWrapperResponse<T extends Parcelable> implements Parcelable {
    public static final Parcelable.Creator<ModelWrapperResponse<?>> CREATOR = new Creator();

    @SerializedName("data")
    private final T data;

    public static final class Creator implements Parcelable.Creator<ModelWrapperResponse<?>> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ModelWrapperResponse<?> createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new ModelWrapperResponse<>(parcel.readParcelable(ModelWrapperResponse.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ModelWrapperResponse<?>[] newArray(int i) {
            return new ModelWrapperResponse[i];
        }
    }

    public ModelWrapperResponse(T t6) {
        k.f(t6, "data");
        this.data = t6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModelWrapperResponse copy$default(ModelWrapperResponse modelWrapperResponse, Parcelable parcelable, int i, Object obj) {
        if ((i & 1) != 0) {
            parcelable = modelWrapperResponse.data;
        }
        return modelWrapperResponse.copy(parcelable);
    }

    public final T component1() {
        return this.data;
    }

    public final ModelWrapperResponse<T> copy(T t6) {
        k.f(t6, "data");
        return new ModelWrapperResponse<>(t6);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ModelWrapperResponse) && k.a(this.data, ((ModelWrapperResponse) obj).data);
    }

    public final T getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return "ModelWrapperResponse(data=" + this.data + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        k.f(parcel, "dest");
        parcel.writeParcelable(this.data, i);
    }
}
