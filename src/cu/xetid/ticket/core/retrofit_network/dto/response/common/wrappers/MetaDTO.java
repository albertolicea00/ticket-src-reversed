package cu.xetid.ticket.core.retrofit_network.dto.response.common.wrappers;

import R.a;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import p086i9.k;
import v1.d;

/* JADX INFO: loaded from: classes.dex */
public final class MetaDTO implements Parcelable {
    public static final Parcelable.Creator<MetaDTO> CREATOR = new Creator();

    @SerializedName("current_page")
    private final int currentPage;

    @SerializedName("last_page")
    private final int lastPage;

    @SerializedName("total")
    private final int total;

    public static final class Creator implements Parcelable.Creator<MetaDTO> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MetaDTO createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new MetaDTO(parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MetaDTO[] newArray(int i) {
            return new MetaDTO[i];
        }
    }

    public MetaDTO(int i, int i8, int i10) {
        this.currentPage = i;
        this.total = i8;
        this.lastPage = i10;
    }

    public static /* synthetic */ MetaDTO copy$default(MetaDTO metaDTO, int i, int i8, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i = metaDTO.currentPage;
        }
        if ((i11 & 2) != 0) {
            i8 = metaDTO.total;
        }
        if ((i11 & 4) != 0) {
            i10 = metaDTO.lastPage;
        }
        return metaDTO.copy(i, i8, i10);
    }

    public final int component1() {
        return this.currentPage;
    }

    public final int component2() {
        return this.total;
    }

    public final int component3() {
        return this.lastPage;
    }

    public final MetaDTO copy(int i, int i8, int i10) {
        return new MetaDTO(i, i8, i10);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MetaDTO)) {
            return false;
        }
        MetaDTO metaDTO = (MetaDTO) obj;
        return this.currentPage == metaDTO.currentPage && this.total == metaDTO.total && this.lastPage == metaDTO.lastPage;
    }

    public final int getCurrentPage() {
        return this.currentPage;
    }

    public final int getLastPage() {
        return this.lastPage;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        return (((this.currentPage * 31) + this.total) * 31) + this.lastPage;
    }

    public String toString() {
        int i = this.currentPage;
        int i8 = this.total;
        return a.n(d.c(i, i8, "MetaDTO(currentPage=", ", total=", ", lastPage="), this.lastPage, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        k.f(parcel, "dest");
        parcel.writeInt(this.currentPage);
        parcel.writeInt(this.total);
        parcel.writeInt(this.lastPage);
    }
}
