package cu.xetid.ticket.recovered;

import java.util.Objects;

/** Recovered from obfuscated {@code k5.c}; name from toString(). */
public final class NotificationMessageModel {
    private final String message;
    private final String type;

    public NotificationMessageModel(String message, String type) {
        this.message = Objects.requireNonNull(message, "message");
        this.type = Objects.requireNonNull(type, "type");
    }

    public String getMessage() { return message; }
    public String getType() { return type; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof NotificationMessageModel)) return false;
        NotificationMessageModel other = (NotificationMessageModel) o;
        return message.equals(other.message) && type.equals(other.type);
    }

    @Override public int hashCode() { return message.hashCode() * 31 + type.hashCode(); }

    @Override public String toString() { return "NotificationMessageModel(message=" + message + ", type=" + type + ")"; }
}
