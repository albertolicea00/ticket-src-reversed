package cu.xetid.ticket.recovered;

import java.util.ArrayList;

/**
 * Recovered from obfuscated {@code k5.b}; name from toString(). The data field is typed {@code ArrayList} in the
 * APK; element type from NotificationsWrapperKt, which casts each item to {@code k5.d}. No null checks in the APK.
 */
public final class NotificationItem {
    private final ArrayList<NotificationModel> data;
    private final Meta meta;

    public NotificationItem(ArrayList<NotificationModel> data, Meta meta) {
        this.data = data;
        this.meta = meta;
    }

    public ArrayList<NotificationModel> getData() { return data; }
    public Meta getMeta() { return meta; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof NotificationItem)) return false;
        NotificationItem other = (NotificationItem) o;
        return data.equals(other.data) && meta.equals(other.meta);
    }

    @Override public int hashCode() { return data.hashCode() * 31 + meta.hashCode(); }

    @Override public String toString() { return "NotificationItem(data=" + data + ", meta=" + meta + ")"; }
}
