package cu.xetid.ticket.core.ui.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Kotlin data class; itemId defaults to null. CREATOR is Z5.n(21) in the APK; inlined from smali. */
@Keep
public final class PaymentArgs implements Parcelable {
    public static final Parcelable.Creator<PaymentArgs> CREATOR = new Parcelable.Creator<PaymentArgs>() {
        @Override public PaymentArgs createFromParcel(Parcel in) {
            Integer itemId = in.readInt() == 0 ? null : in.readInt();
            String returnUrl = in.readString();
            String cancelUrl = in.readString();
            int size = in.readInt();
            List<LinkArgs> links = new ArrayList<>(size);
            for (int i = 0; i != size; i++) links.add(LinkArgs.CREATOR.createFromParcel(in));
            return new PaymentArgs(itemId, returnUrl, cancelUrl, links);
        }
        @Override public PaymentArgs[] newArray(int size) { return new PaymentArgs[size]; }
    };

    private final Integer itemId;
    private final String returnUrl;
    private final String cancelUrl;
    private final List<LinkArgs> links;

    public PaymentArgs(Integer itemId, String returnUrl, String cancelUrl, List<LinkArgs> links) {
        this.itemId = itemId;
        this.returnUrl = returnUrl;
        this.cancelUrl = cancelUrl;
        this.links = Objects.requireNonNull(links, "links");
    }

    public Integer getItemId() { return itemId; }
    public String getReturnUrl() { return returnUrl; }
    public String getCancelUrl() { return cancelUrl; }
    public List<LinkArgs> getLinks() { return links; }

    public PaymentArgs copy(Integer itemId, String returnUrl, String cancelUrl, List<LinkArgs> links) {
        return new PaymentArgs(itemId, returnUrl, cancelUrl, links);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PaymentArgs)) return false;
        PaymentArgs other = (PaymentArgs) o;
        return Objects.equals(itemId, other.itemId) && Objects.equals(returnUrl, other.returnUrl)
                && Objects.equals(cancelUrl, other.cancelUrl) && links.equals(other.links);
    }

    @Override public int hashCode() {
        int result = Objects.hashCode(itemId);
        result = result * 31 + Objects.hashCode(returnUrl);
        result = result * 31 + Objects.hashCode(cancelUrl);
        return result * 31 + links.hashCode();
    }

    @Override public String toString() {
        return "PaymentArgs(itemId=" + itemId + ", returnUrl=" + returnUrl + ", cancelUrl=" + cancelUrl + ", links=" + links + ")";
    }

    @Override public int describeContents() { return 0; }

    @Override public void writeToParcel(Parcel dest, int flags) {
        if (itemId == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(itemId);
        }
        dest.writeString(returnUrl);
        dest.writeString(cancelUrl);
        dest.writeInt(links.size());
        for (LinkArgs link : links) link.writeToParcel(dest, flags);
    }
}
