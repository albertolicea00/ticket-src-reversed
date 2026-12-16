package cu.xetid.ticket.feature.bookings.model;

import A.y;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p086i9.f;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public final class TransportDataAdditionalList implements Parcelable {

    @SerializedName("coordenadas")
    private final List<TransportDataAdditional> data;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    public static final Parcelable.Creator<TransportDataAdditionalList> CREATOR = new Creator();

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final TransportDataAdditionalList dataFromJson(String str) {
            Object objFromJson = new Gson().fromJson(str, new TypeToken<List<? extends TransportDataAdditional>>() { // from class: cu.xetid.ticket.feature.bookings.model.TransportDataAdditionalList$Companion$dataFromJson$listType$1
            }.getType());
            k.e(objFromJson, "fromJson(...)");
            return new TransportDataAdditionalList((List) objFromJson);
        }

        private Companion() {
        }
    }

    public static final class Creator implements Parcelable.Creator<TransportDataAdditionalList> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TransportDataAdditionalList createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            int iR = 0;
            while (iR != i) {
                iR = y.r(TransportDataAdditional.CREATOR, parcel, arrayList, iR, 1);
            }
            return new TransportDataAdditionalList(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TransportDataAdditionalList[] newArray(int i) {
            return new TransportDataAdditionalList[i];
        }
    }

    public TransportDataAdditionalList(List<TransportDataAdditional> list) {
        k.f(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TransportDataAdditionalList copy$default(TransportDataAdditionalList transportDataAdditionalList, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = transportDataAdditionalList.data;
        }
        return transportDataAdditionalList.copy(list);
    }

    public final List<TransportDataAdditional> component1() {
        return this.data;
    }

    public final TransportDataAdditionalList copy(List<TransportDataAdditional> list) {
        k.f(list, "data");
        return new TransportDataAdditionalList(list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TransportDataAdditionalList) && k.a(this.data, ((TransportDataAdditionalList) obj).data);
    }

    public final List<TransportDataAdditional> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return "TransportDataAdditionalList(data=" + this.data + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        k.f(parcel, "dest");
        Iterator itZ = y.z(this.data, parcel);
        while (itZ.hasNext()) {
            ((TransportDataAdditional) itZ.next()).writeToParcel(parcel, i);
        }
    }
}
