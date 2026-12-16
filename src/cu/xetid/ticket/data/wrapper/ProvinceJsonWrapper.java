package cu.xetid.ticket.data.wrapper;

import A.y;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p086i9.k;
import p154q6.e;

/* JADX INFO: loaded from: classes.dex */
public final class ProvinceJsonWrapper implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<ProvinceJsonWrapper> CREATOR = new Creator();

    @SerializedName("data")
    private final List<e> data;

    public static final class Creator implements Parcelable.Creator<ProvinceJsonWrapper> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProvinceJsonWrapper createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            int iR = 0;
            while (iR != i) {
                iR = y.r(e.CREATOR, parcel, arrayList, iR, 1);
            }
            return new ProvinceJsonWrapper(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProvinceJsonWrapper[] newArray(int i) {
            return new ProvinceJsonWrapper[i];
        }
    }

    public ProvinceJsonWrapper(List<e> list) {
        k.f(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProvinceJsonWrapper copy$default(ProvinceJsonWrapper provinceJsonWrapper, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = provinceJsonWrapper.data;
        }
        return provinceJsonWrapper.copy(list);
    }

    public final List<e> component1() {
        return this.data;
    }

    public final ProvinceJsonWrapper copy(List<e> list) {
        k.f(list, "data");
        return new ProvinceJsonWrapper(list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ProvinceJsonWrapper) && k.a(this.data, ((ProvinceJsonWrapper) obj).data);
    }

    public final List<e> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return "ProvinceJsonWrapper(data=" + this.data + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        k.f(parcel, "dest");
        Iterator itZ = y.z(this.data, parcel);
        while (itZ.hasNext()) {
            ((e) itZ.next()).writeToParcel(parcel, i);
        }
    }
}
