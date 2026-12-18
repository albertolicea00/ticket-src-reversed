package cu.xetid.ticket.core.retrofit_network.dto.response.common.wrappers;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

public final class MetaDTO implements Parcelable {
    public static final Parcelable.Creator<MetaDTO> CREATOR = new Parcelable.Creator<MetaDTO>() {
        @Override public MetaDTO createFromParcel(Parcel in) { return new MetaDTO(in.readInt(), in.readInt(), in.readInt()); }
        @Override public MetaDTO[] newArray(int size) { return new MetaDTO[size]; }
    };

    @SerializedName("current_page")
    private final int currentPage;
    @SerializedName("total")
    private final int total;
    @SerializedName("last_page")
    private final int lastPage;

    public MetaDTO(int currentPage, int total, int lastPage) {
        this.currentPage = currentPage;
        this.total = total;
        this.lastPage = lastPage;
    }

    public int getCurrentPage() { return currentPage; }
    public int getTotal() { return total; }
    public int getLastPage() { return lastPage; }

    public MetaDTO copy(int currentPage, int total, int lastPage) { return new MetaDTO(currentPage, total, lastPage); }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MetaDTO)) return false;
        MetaDTO other = (MetaDTO) o;
        return currentPage == other.currentPage && total == other.total && lastPage == other.lastPage;
    }

    @Override public int hashCode() { return (currentPage * 31 + total) * 31 + lastPage; }

    @Override public String toString() { return "MetaDTO(currentPage=" + currentPage + ", total=" + total + ", lastPage=" + lastPage + ")"; }

    @Override public int describeContents() { return 0; }

    @Override public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(currentPage);
        dest.writeInt(total);
        dest.writeInt(lastPage);
    }
}
