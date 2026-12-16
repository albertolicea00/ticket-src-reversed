package cu.xetid.ticket.core.ui.data.model;

import A.y;
import Z5.n;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import p072h1.b;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class LinkArgs implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<LinkArgs> CREATOR = new n(20);
    private final String href;
    private final String method;
    private final String rel;

    public LinkArgs(String str, String str2, String str3) {
        k.f(str, "method");
        k.f(str2, "rel");
        k.f(str3, "href");
        this.method = str;
        this.rel = str2;
        this.href = str3;
    }

    public static /* synthetic */ LinkArgs copy$default(LinkArgs linkArgs, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = linkArgs.method;
        }
        if ((i & 2) != 0) {
            str2 = linkArgs.rel;
        }
        if ((i & 4) != 0) {
            str3 = linkArgs.href;
        }
        return linkArgs.copy(str, str2, str3);
    }

    public final String component1() {
        return this.method;
    }

    public final String component2() {
        return this.rel;
    }

    public final String component3() {
        return this.href;
    }

    public final LinkArgs copy(String str, String str2, String str3) {
        k.f(str, "method");
        k.f(str2, "rel");
        k.f(str3, "href");
        return new LinkArgs(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinkArgs)) {
            return false;
        }
        LinkArgs linkArgs = (LinkArgs) obj;
        return k.a(this.method, linkArgs.method) && k.a(this.rel, linkArgs.rel) && k.a(this.href, linkArgs.href);
    }

    public final String getHref() {
        return this.href;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getRel() {
        return this.rel;
    }

    public int hashCode() {
        return this.href.hashCode() + y.s(this.rel, this.method.hashCode() * 31, 31);
    }

    public String toString() {
        String str = this.method;
        String str2 = this.rel;
        return b.H(b.J("LinkArgs(method=", str, ", rel=", str2, ", href="), this.href, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        k.f(parcel, "dest");
        parcel.writeString(this.method);
        parcel.writeString(this.rel);
        parcel.writeString(this.href);
    }
}
