package cu.xetid.ticket.core.retrofit_network.wrapper;

import cu.xetid.ticket.recovered.NotificationIdsWrapperModel;
import cu.xetid.ticket.recovered.NotificationItem;
import cu.xetid.ticket.recovered.NotificationModel;
import cu.xetid.ticket.recovered.NotificationStatus;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Kotlin file facade for the {@code getSendNotificationsIds} extension. */
public final class NotificationsWrapperKt {
    private NotificationsWrapperKt() { }

    /**
     * Collects the ids of notifications whose status is {@link NotificationStatus#Send}. The APK walks the list
     * with a Kotlin map() whose Unit results are discarded; only the filtering side effect is kept here.
     */
    public static NotificationIdsWrapperModel getSendNotificationsIds(NotificationItem item) {
        Objects.requireNonNull(item, "<this>");
        ArrayList<NotificationModel> sent = new ArrayList<>();
        for (NotificationModel model : item.getData()) {
            if (model.getStatus() == NotificationStatus.Send) sent.add(model);
        }
        ArrayList<String> ids = new ArrayList<>(sent.size());
        for (NotificationModel model : sent) ids.add(model.getId());
        return new NotificationIdsWrapperModel(toList(ids));
    }

    // Kotlin Iterable.toList() on a Collection.
    private static <T> List<T> toList(List<T> list) {
        switch (list.size()) {
            case 0: return Collections.emptyList();
            case 1: return Collections.singletonList(list.get(0));
            default: return new ArrayList<>(list);
        }
    }
}
