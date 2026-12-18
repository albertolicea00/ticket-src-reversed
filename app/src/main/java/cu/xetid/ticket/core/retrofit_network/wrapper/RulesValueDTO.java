package cu.xetid.ticket.core.retrofit_network.wrapper;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/** Kotlin data class; every field defaults to null. */
public final class RulesValueDTO implements Parcelable {
    public static final Parcelable.Creator<RulesValueDTO> CREATOR = new Parcelable.Creator<RulesValueDTO>() {
        @Override public RulesValueDTO createFromParcel(Parcel in) {
            return new RulesValueDTO(in.readString(), in.readString(), in.readString(), in.readString());
        }
        @Override public RulesValueDTO[] newArray(int size) { return new RulesValueDTO[size]; }
    };

    @SerializedName("cantidad")
    private final String quantity;
    @SerializedName("rango")
    private final String range;
    @SerializedName("from")
    private final String dateFrom;
    @SerializedName("to")
    private final String dateTo;

    public RulesValueDTO() { this(null, null, null, null); }

    public RulesValueDTO(String quantity, String range, String dateFrom, String dateTo) {
        this.quantity = quantity;
        this.range = range;
        this.dateFrom = dateFrom;
        this.dateTo = dateTo;
    }

    /** Companion extension {@code String.rulesValuesFormJson()} in the original. */
    public static RulesValueDTO rulesValuesFormJson(String json) {
        Objects.requireNonNull(json, "<this>");
        return Objects.requireNonNull(new Gson().fromJson(json, RulesValueDTO.class), "fromJson(...)");
    }

    public String getQuantity() { return quantity; }
    public String getRange() { return range; }
    public String getDateFrom() { return dateFrom; }
    public String getDateTo() { return dateTo; }

    public RulesValueDTO copy(String quantity, String range, String dateFrom, String dateTo) {
        return new RulesValueDTO(quantity, range, dateFrom, dateTo);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RulesValueDTO)) return false;
        RulesValueDTO other = (RulesValueDTO) o;
        return Objects.equals(quantity, other.quantity) && Objects.equals(range, other.range)
                && Objects.equals(dateFrom, other.dateFrom) && Objects.equals(dateTo, other.dateTo);
    }

    @Override public int hashCode() {
        int result = Objects.hashCode(quantity);
        result = result * 31 + Objects.hashCode(range);
        result = result * 31 + Objects.hashCode(dateFrom);
        return result * 31 + Objects.hashCode(dateTo);
    }

    @Override public String toString() {
        return "RulesValueDTO(quantity=" + quantity + ", range=" + range + ", dateFrom=" + dateFrom + ", dateTo=" + dateTo + ")";
    }

    @Override public int describeContents() { return 0; }

    @Override public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(quantity);
        dest.writeString(range);
        dest.writeString(dateFrom);
        dest.writeString(dateTo);
    }
}
