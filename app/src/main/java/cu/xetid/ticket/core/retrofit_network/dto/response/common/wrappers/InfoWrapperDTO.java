package cu.xetid.ticket.core.retrofit_network.dto.response.common.wrappers;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public final class InfoWrapperDTO implements Parcelable {
    public static final Parcelable.Creator<InfoWrapperDTO> CREATOR = new Parcelable.Creator<InfoWrapperDTO>() {
        @Override public InfoWrapperDTO createFromParcel(Parcel in) { return new InfoWrapperDTO(InfoDTO.CREATOR.createFromParcel(in)); }
        @Override public InfoWrapperDTO[] newArray(int size) { return new InfoWrapperDTO[size]; }
    };

    @SerializedName("info")
    private final InfoDTO info;

    public InfoWrapperDTO(InfoDTO info) { this.info = Objects.requireNonNull(info, "info"); }

    public InfoDTO getInfo() { return info; }

    public InfoWrapperDTO copy(InfoDTO info) { return new InfoWrapperDTO(info); }

    @Override public boolean equals(Object o) { return this == o || (o instanceof InfoWrapperDTO && info.equals(((InfoWrapperDTO) o).info)); }
    @Override public int hashCode() { return info.hashCode(); }
    @Override public String toString() { return "InfoWrapperDTO(info=" + info + ")"; }

    @Override public int describeContents() { return 0; }
    @Override public void writeToParcel(Parcel dest, int flags) { info.writeToParcel(dest, flags); }
}
