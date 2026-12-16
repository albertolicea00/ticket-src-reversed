package cu.xetid.ticket.data.wrapper;

import A.y;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p086i9.k;
import p154q6.b;

/* JADX INFO: loaded from: classes.dex */
public final class MunicipalityJsonWrapper implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<MunicipalityJsonWrapper> CREATOR = new Creator();

    @SerializedName("data")
    private final List<b> data;

    public static final class Creator implements Parcelable.Creator<MunicipalityJsonWrapper> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MunicipalityJsonWrapper createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            int iR = 0;
            while (iR != i) {
                iR = y.r(b.CREATOR, parcel, arrayList, iR, 1);
            }
            return new MunicipalityJsonWrapper(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MunicipalityJsonWrapper[] newArray(int i) {
            return new MunicipalityJsonWrapper[i];
        }
    }

    public MunicipalityJsonWrapper(List<b> list) {
        k.f(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MunicipalityJsonWrapper copy$default(MunicipalityJsonWrapper municipalityJsonWrapper, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = municipalityJsonWrapper.data;
        }
        return municipalityJsonWrapper.copy(list);
    }

    public final List<b> component1() {
        return this.data;
    }

    public final MunicipalityJsonWrapper copy(List<b> list) {
        k.f(list, "data");
        return new MunicipalityJsonWrapper(list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MunicipalityJsonWrapper) && k.a(this.data, ((MunicipalityJsonWrapper) obj).data);
    }

    public final List<b> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return "MunicipalityJsonWrapper(data=" + this.data + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        k.f(parcel, "dest");
        Iterator itZ = y.z(this.data, parcel);
        while (itZ.hasNext()) {
            ((b) itZ.next()).writeToParcel(parcel, i);
        }
    }
}
