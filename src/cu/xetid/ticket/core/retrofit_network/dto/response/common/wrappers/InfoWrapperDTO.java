package cu.xetid.ticket.core.retrofit_network.dto.response.common.wrappers;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public final class InfoWrapperDTO implements Parcelable {
    public static final Parcelable.Creator<InfoWrapperDTO> CREATOR = new Creator();

    @SerializedName("info")
    private final InfoDTO info;

    public static final class Creator implements Parcelable.Creator<InfoWrapperDTO> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InfoWrapperDTO createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new InfoWrapperDTO(InfoDTO.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InfoWrapperDTO[] newArray(int i) {
            return new InfoWrapperDTO[i];
        }
    }

    public InfoWrapperDTO(InfoDTO infoDTO) {
        k.f(infoDTO, "info");
        this.info = infoDTO;
    }

    public static /* synthetic */ InfoWrapperDTO copy$default(InfoWrapperDTO infoWrapperDTO, InfoDTO infoDTO, int i, Object obj) {
        if ((i & 1) != 0) {
            infoDTO = infoWrapperDTO.info;
        }
        return infoWrapperDTO.copy(infoDTO);
    }

    public final InfoDTO component1() {
        return this.info;
    }

    public final InfoWrapperDTO copy(InfoDTO infoDTO) {
        k.f(infoDTO, "info");
        return new InfoWrapperDTO(infoDTO);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InfoWrapperDTO) && k.a(this.info, ((InfoWrapperDTO) obj).info);
    }

    public final InfoDTO getInfo() {
        return this.info;
    }

    public int hashCode() {
        return this.info.hashCode();
    }

    public String toString() {
        return "InfoWrapperDTO(info=" + this.info + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        k.f(parcel, "dest");
        this.info.writeToParcel(parcel, i);
    }
}
