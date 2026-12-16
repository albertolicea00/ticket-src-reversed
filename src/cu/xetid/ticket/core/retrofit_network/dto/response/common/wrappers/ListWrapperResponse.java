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
public final class ListWrapperResponse<T extends Parcelable> implements Parcelable {
    public static final Parcelable.Creator<ListWrapperResponse<?>> CREATOR = new Creator();

    @SerializedName("data")
    private final List<T> data;

    public static final class Creator implements Parcelable.Creator<ListWrapperResponse<?>> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ListWrapperResponse<?> createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i8 = 0; i8 != i; i8++) {
                arrayList.add(parcel.readParcelable(ListWrapperResponse.class.getClassLoader()));
            }
            return new ListWrapperResponse<>(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ListWrapperResponse<?>[] newArray(int i) {
            return new ListWrapperResponse[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ListWrapperResponse(List<? extends T> list) {
        k.f(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ListWrapperResponse copy$default(ListWrapperResponse listWrapperResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = listWrapperResponse.data;
        }
        return listWrapperResponse.copy(list);
    }

    public final List<T> component1() {
        return this.data;
    }

    public final ListWrapperResponse<T> copy(List<? extends T> list) {
        k.f(list, "data");
        return new ListWrapperResponse<>(list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ListWrapperResponse) && k.a(this.data, ((ListWrapperResponse) obj).data);
    }

    public final List<T> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return "ListWrapperResponse(data=" + this.data + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        k.f(parcel, "dest");
        Iterator itZ = y.z(this.data, parcel);
        while (itZ.hasNext()) {
            parcel.writeParcelable((Parcelable) itZ.next(), i);
        }
    }
}
