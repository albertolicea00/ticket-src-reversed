package cu.xetid.ticket.core.retrofit_network.dto.response.common.wrappers;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/** Kotlin data class; defaults: code = -1, message = null. */
public final class InfoDTO implements Parcelable {
    public static final Parcelable.Creator<InfoDTO> CREATOR = new Parcelable.Creator<InfoDTO>() {
        @Override public InfoDTO createFromParcel(Parcel in) { return new InfoDTO(in.readInt() != 0, in.readInt(), in.readString()); }
        @Override public InfoDTO[] newArray(int size) { return new InfoDTO[size]; }
    };

    @SerializedName("success")
    private final boolean isSuccess;
    @SerializedName("code")
    private final int code;
    @SerializedName("message")
    private final String message;

    public InfoDTO(boolean isSuccess, int code, String message) {
        this.isSuccess = isSuccess;
        this.code = code;
        this.message = message;
    }

    public boolean isSuccess() { return isSuccess; }
    public int getCode() { return code; }
    public String getMessage() { return message; }

    public InfoDTO copy(boolean isSuccess, int code, String message) { return new InfoDTO(isSuccess, code, message); }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof InfoDTO)) return false;
        InfoDTO other = (InfoDTO) o;
        return isSuccess == other.isSuccess && code == other.code && Objects.equals(message, other.message);
    }

    @Override public int hashCode() { return ((isSuccess ? 1231 : 1237) * 31 + code) * 31 + Objects.hashCode(message); }

    @Override public String toString() { return "InfoDTO(isSuccess=" + isSuccess + ", code=" + code + ", message=" + message + ")"; }

    @Override public int describeContents() { return 0; }

    @Override public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(isSuccess ? 1 : 0);
        dest.writeInt(code);
        dest.writeString(message);
    }
}
