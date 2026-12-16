package cu.xetid.ticket.core.retrofit_network.dto.response.common.wrappers;

import A.y;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public final class PagingWrapperResponse<T extends Parcelable> implements Parcelable {
    public static final Parcelable.Creator<PagingWrapperResponse<?>> CREATOR = new Creator();

    @SerializedName("data")
    private final List<T> data;

    @SerializedName("meta")
    private final MetaDTO meta;

    public static final class Creator implements Parcelable.Creator<PagingWrapperResponse<?>> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PagingWrapperResponse<?> createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i8 = 0; i8 != i; i8++) {
                arrayList.add(parcel.readParcelable(PagingWrapperResponse.class.getClassLoader()));
            }
            return new PagingWrapperResponse<>(arrayList, MetaDTO.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PagingWrapperResponse<?>[] newArray(int i) {
            return new PagingWrapperResponse[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PagingWrapperResponse(List<? extends T> list, MetaDTO metaDTO) {
        k.f(list, "data");
        k.f(metaDTO, "meta");
        this.data = list;
        this.meta = metaDTO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PagingWrapperResponse copy$default(PagingWrapperResponse pagingWrapperResponse, List list, MetaDTO metaDTO, int i, Object obj) {
        if ((i & 1) != 0) {
            list = pagingWrapperResponse.data;
        }
        if ((i & 2) != 0) {
            metaDTO = pagingWrapperResponse.meta;
        }
        return pagingWrapperResponse.copy(list, metaDTO);
    }

    public final List<T> component1() {
        return this.data;
    }

    public final MetaDTO component2() {
        return this.meta;
    }

    public final PagingWrapperResponse<T> copy(List<? extends T> list, MetaDTO metaDTO) {
        k.f(list, "data");
        k.f(metaDTO, "meta");
        return new PagingWrapperResponse<>(list, metaDTO);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PagingWrapperResponse)) {
            return false;
        }
        PagingWrapperResponse pagingWrapperResponse = (PagingWrapperResponse) obj;
        return k.a(this.data, pagingWrapperResponse.data) && k.a(this.meta, pagingWrapperResponse.meta);
    }

    public final List<T> getData() {
        return this.data;
    }

    public final MetaDTO getMeta() {
        return this.meta;
    }

    public int hashCode() {
        return this.meta.hashCode() + (this.data.hashCode() * 31);
    }

    public String toString() {
        return "PagingWrapperResponse(data=" + this.data + ", meta=" + this.meta + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        k.f(parcel, "dest");
        Iterator itZ = y.z(this.data, parcel);
        while (itZ.hasNext()) {
            parcel.writeParcelable((Parcelable) itZ.next(), i);
        }
        this.meta.writeToParcel(parcel, i);
    }
}
