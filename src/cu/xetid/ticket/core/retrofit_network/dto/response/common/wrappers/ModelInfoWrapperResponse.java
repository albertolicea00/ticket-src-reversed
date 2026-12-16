package cu.xetid.ticket.core.retrofit_network.dto.response.common.wrappers;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public final class ModelInfoWrapperResponse<T extends Parcelable> implements Parcelable {
    public static final Parcelable.Creator<ModelInfoWrapperResponse<?>> CREATOR = new Creator();

    @SerializedName("data")
    private final T data;

    @SerializedName("info")
    private final InfoDTO info;

    public static final class Creator implements Parcelable.Creator<ModelInfoWrapperResponse<?>> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ModelInfoWrapperResponse<?> createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new ModelInfoWrapperResponse<>(InfoDTO.CREATOR.createFromParcel(parcel), parcel.readParcelable(ModelInfoWrapperResponse.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ModelInfoWrapperResponse<?>[] newArray(int i) {
            return new ModelInfoWrapperResponse[i];
        }
    }

    public ModelInfoWrapperResponse(InfoDTO infoDTO, T t6) {
        k.f(infoDTO, "info");
        k.f(t6, "data");
        this.info = infoDTO;
        this.data = t6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModelInfoWrapperResponse copy$default(ModelInfoWrapperResponse modelInfoWrapperResponse, InfoDTO infoDTO, Parcelable parcelable, int i, Object obj) {
        if ((i & 1) != 0) {
            infoDTO = modelInfoWrapperResponse.info;
        }
        if ((i & 2) != 0) {
            parcelable = modelInfoWrapperResponse.data;
        }
        return modelInfoWrapperResponse.copy(infoDTO, parcelable);
    }

    public final InfoDTO component1() {
        return this.info;
    }

    public final T component2() {
        return this.data;
    }

    public final ModelInfoWrapperResponse<T> copy(InfoDTO infoDTO, T t6) {
        k.f(infoDTO, "info");
        k.f(t6, "data");
        return new ModelInfoWrapperResponse<>(infoDTO, t6);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModelInfoWrapperResponse)) {
            return false;
        }
        ModelInfoWrapperResponse modelInfoWrapperResponse = (ModelInfoWrapperResponse) obj;
        return k.a(this.info, modelInfoWrapperResponse.info) && k.a(this.data, modelInfoWrapperResponse.data);
    }

    public final T getData() {
        return this.data;
    }

    public final InfoDTO getInfo() {
        return this.info;
    }

    public int hashCode() {
        return this.data.hashCode() + (this.info.hashCode() * 31);
    }

    public String toString() {
        return "ModelInfoWrapperResponse(info=" + this.info + ", data=" + this.data + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        k.f(parcel, "dest");
        this.info.writeToParcel(parcel, i);
        parcel.writeParcelable(this.data, i);
    }
}
