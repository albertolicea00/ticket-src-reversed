package cu.xetid.ticket.core.ui.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.Objects;

/** CREATOR is the shared obfuscated creator Z5.n(20) in the APK; inlined here from smali. */
@Keep
public final class LinkArgs implements Parcelable {
    public static final Parcelable.Creator<LinkArgs> CREATOR = new Parcelable.Creator<LinkArgs>() {
        @Override public LinkArgs createFromParcel(Parcel in) { return new LinkArgs(in.readString(), in.readString(), in.readString()); }
        @Override public LinkArgs[] newArray(int size) { return new LinkArgs[size]; }
    };

    private final String method;
    private final String rel;
    private final String href;

    public LinkArgs(String method, String rel, String href) {
        this.method = Objects.requireNonNull(method, "method");
        this.rel = Objects.requireNonNull(rel, "rel");
        this.href = Objects.requireNonNull(href, "href");
    }

    public String getMethod() { return method; }
    public String getRel() { return rel; }
    public String getHref() { return href; }

    public LinkArgs copy(String method, String rel, String href) { return new LinkArgs(method, rel, href); }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LinkArgs)) return false;
        LinkArgs other = (LinkArgs) o;
        return method.equals(other.method) && rel.equals(other.rel) && href.equals(other.href);
    }

    @Override public int hashCode() { return (method.hashCode() * 31 + rel.hashCode()) * 31 + href.hashCode(); }

    @Override public String toString() { return "LinkArgs(method=" + method + ", rel=" + rel + ", href=" + href + ")"; }

    @Override public int describeContents() { return 0; }

    @Override public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(method);
        dest.writeString(rel);
        dest.writeString(href);
    }
}
