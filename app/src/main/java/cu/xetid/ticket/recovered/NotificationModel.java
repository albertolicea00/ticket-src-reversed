package cu.xetid.ticket.recovered;

import java.util.Objects;

/**
 * Recovered from obfuscated {@code k5.d}; name from toString(). The APK also keeps an R8-specialized copy that
 * replaces only status ({@code k5.d.a}); it is rebuilt as {@link #withStatus}.
 */
public final class NotificationModel {
    private final String id;
    private final NotificationMessageModel message;
    private final String destination;
    private final String sender;
    private final String type;
    private final NotificationStatus status;

    public NotificationModel(String id, NotificationMessageModel message, String destination, String sender,
                             String type, NotificationStatus status) {
        this.id = Objects.requireNonNull(id, "id");
        this.message = message;
        this.destination = Objects.requireNonNull(destination, "destination");
        this.sender = sender;
        this.type = Objects.requireNonNull(type, "type");
        this.status = Objects.requireNonNull(status, "status");
    }

    public static NotificationModel withStatus(NotificationModel model, NotificationStatus status) {
        return new NotificationModel(model.id, model.message, model.destination, model.sender, model.type, status);
    }

    public String getId() { return id; }
    public NotificationMessageModel getMessage() { return message; }
    public String getDestination() { return destination; }
    public String getSender() { return sender; }
    public String getType() { return type; }
    public NotificationStatus getStatus() { return status; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof NotificationModel)) return false;
        NotificationModel other = (NotificationModel) o;
        return id.equals(other.id) && Objects.equals(message, other.message) && destination.equals(other.destination)
                && Objects.equals(sender, other.sender) && type.equals(other.type) && status == other.status;
    }

    @Override public int hashCode() {
        int result = id.hashCode();
        result = result * 31 + Objects.hashCode(message);
        result = result * 31 + destination.hashCode();
        result = result * 31 + Objects.hashCode(sender);
        result = result * 31 + type.hashCode();
        return result * 31 + status.hashCode();
    }

    @Override public String toString() {
        return "NotificationModel(id=" + id + ", message=" + message + ", destination=" + destination + ", sender="
                + sender + ", type=" + type + ", status=" + status + ")";
    }
}
