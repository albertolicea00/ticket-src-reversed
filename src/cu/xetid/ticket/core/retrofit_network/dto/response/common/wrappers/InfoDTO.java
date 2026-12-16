package cu.xetid.ticket.core.retrofit_network.dto.response.common.wrappers;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import p072h1.b;
import p086i9.f;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public final class InfoDTO implements Parcelable {
    public static final Parcelable.Creator<InfoDTO> CREATOR = new Creator();

    @SerializedName("code")
    private final int code;

    @SerializedName("success")
    private final boolean isSuccess;

    @SerializedName("message")
    private final String message;

    public static final class Creator implements Parcelable.Creator<InfoDTO> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InfoDTO createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new InfoDTO(parcel.readInt() != 0, parcel.readInt(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InfoDTO[] newArray(int i) {
            return new InfoDTO[i];
        }
    }

    public InfoDTO(boolean z10, int i, String str) {
        this.isSuccess = z10;
        this.code = i;
        this.message = str;
    }

    public static /* synthetic */ InfoDTO copy$default(InfoDTO infoDTO, boolean z10, int i, String str, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            z10 = infoDTO.isSuccess;
        }
        if ((i8 & 2) != 0) {
            i = infoDTO.code;
        }
        if ((i8 & 4) != 0) {
            str = infoDTO.message;
        }
        return infoDTO.copy(z10, i, str);
    }

    public final boolean component1() {
        return this.isSuccess;
    }

    public final int component2() {
        return this.code;
    }

    public final String component3() {
        return this.message;
    }

    public final InfoDTO copy(boolean z10, int i, String str) {
        return new InfoDTO(z10, i, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfoDTO)) {
            return false;
        }
        InfoDTO infoDTO = (InfoDTO) obj;
        return this.isSuccess == infoDTO.isSuccess && this.code == infoDTO.code && k.a(this.message, infoDTO.message);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int i = (((this.isSuccess ? 1231 : 1237) * 31) + this.code) * 31;
        String str = this.message;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    public String toString() {
        boolean z10 = this.isSuccess;
        int i = this.code;
        String str = this.message;
        StringBuilder sb = new StringBuilder("InfoDTO(isSuccess=");
        sb.append(z10);
        sb.append(", code=");
        sb.append(i);
        sb.append(", message=");
        return b.H(sb, str, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        k.f(parcel, "dest");
        parcel.writeInt(this.isSuccess ? 1 : 0);
        parcel.writeInt(this.code);
        parcel.writeString(this.message);
    }

    public /* synthetic */ InfoDTO(boolean z10, int i, String str, int i8, f fVar) {
        this(z10, (i8 & 2) != 0 ? -1 : i, (i8 & 4) != 0 ? null : str);
    }
}
