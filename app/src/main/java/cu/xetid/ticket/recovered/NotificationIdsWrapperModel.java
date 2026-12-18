package cu.xetid.ticket.recovered;

import java.util.List;
import java.util.Objects;

/**
 * Recovered from obfuscated {@code k5.a}; name from toString(). Element type from
 * NotificationsWrapperKt.getSendNotificationsIds, which collects NotificationModel ids.
 */
public final class NotificationIdsWrapperModel {
    private final List<String> data;

    public NotificationIdsWrapperModel(List<String> data) { this.data = Objects.requireNonNull(data, "data"); }

    public List<String> getData() { return data; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        return o instanceof NotificationIdsWrapperModel && data.equals(((NotificationIdsWrapperModel) o).data);
    }

    @Override public int hashCode() { return data.hashCode(); }

    @Override public String toString() { return "NotificationIdsWrapperModel(data=" + data + ")"; }
}
