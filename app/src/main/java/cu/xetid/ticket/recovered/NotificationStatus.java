package cu.xetid.ticket.recovered;

import java.util.Locale;

/**
 * Recovered from obfuscated enum {@code k5.e}. Low confidence name: enums carry no class name in toString();
 * named after the NotificationModel.status field. toString() returns the lowercased constant name.
 */
public enum NotificationStatus {
    Received,
    Read,
    Send;

    @Override public String toString() { return super.toString().toLowerCase(Locale.ROOT); }
}
