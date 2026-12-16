package cu.xetid.ticket.core.ui.data.model;

import A.y;
import Z5.n;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.Iterator;
import java.util.List;
import p072h1.b;
import p086i9.f;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class PaymentArgs implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<PaymentArgs> CREATOR = new n(21);
    private final String cancelUrl;
    private final Integer itemId;
    private final List<LinkArgs> links;
    private final String returnUrl;

    public PaymentArgs(Integer num, String str, String str2, List<LinkArgs> list) {
        k.f(list, "links");
        this.itemId = num;
        this.returnUrl = str;
        this.cancelUrl = str2;
        this.links = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentArgs copy$default(PaymentArgs paymentArgs, Integer num, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = paymentArgs.itemId;
        }
        if ((i & 2) != 0) {
            str = paymentArgs.returnUrl;
        }
        if ((i & 4) != 0) {
            str2 = paymentArgs.cancelUrl;
        }
        if ((i & 8) != 0) {
            list = paymentArgs.links;
        }
        return paymentArgs.copy(num, str, str2, list);
    }

    public final Integer component1() {
        return this.itemId;
    }

    public final String component2() {
        return this.returnUrl;
    }

    public final String component3() {
        return this.cancelUrl;
    }

    public final List<LinkArgs> component4() {
        return this.links;
    }

    public final PaymentArgs copy(Integer num, String str, String str2, List<LinkArgs> list) {
        k.f(list, "links");
        return new PaymentArgs(num, str, str2, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaymentArgs)) {
            return false;
        }
        PaymentArgs paymentArgs = (PaymentArgs) obj;
        return k.a(this.itemId, paymentArgs.itemId) && k.a(this.returnUrl, paymentArgs.returnUrl) && k.a(this.cancelUrl, paymentArgs.cancelUrl) && k.a(this.links, paymentArgs.links);
    }

    public final String getCancelUrl() {
        return this.cancelUrl;
    }

    public final Integer getItemId() {
        return this.itemId;
    }

    public final List<LinkArgs> getLinks() {
        return this.links;
    }

    public final String getReturnUrl() {
        return this.returnUrl;
    }

    public int hashCode() {
        Integer num = this.itemId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.returnUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cancelUrl;
        return this.links.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "PaymentArgs(itemId=" + this.itemId + ", returnUrl=" + this.returnUrl + ", cancelUrl=" + this.cancelUrl + ", links=" + this.links + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        k.f(parcel, "dest");
        Integer num = this.itemId;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            b.O(parcel, 1, num);
        }
        parcel.writeString(this.returnUrl);
        parcel.writeString(this.cancelUrl);
        Iterator itZ = y.z(this.links, parcel);
        while (itZ.hasNext()) {
            ((LinkArgs) itZ.next()).writeToParcel(parcel, i);
        }
    }

    public /* synthetic */ PaymentArgs(Integer num, String str, String str2, List list, int i, f fVar) {
        this((i & 1) != 0 ? null : num, str, str2, list);
    }
}
