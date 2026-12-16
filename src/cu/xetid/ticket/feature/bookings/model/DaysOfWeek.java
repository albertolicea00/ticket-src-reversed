package cu.xetid.ticket.feature.bookings.model;

import C8.f;
import cu.xetid.ticket.R;
import p021b9.a;

/* JADX INFO: loaded from: classes.dex */
public enum DaysOfWeek {
    SUNDAY(R.string.sunday, "domingo"),
    MONDAY(R.string.monday, "lunes"),
    TUESDAY(R.string.tuesday, "martes"),
    WEDNESDAY(R.string.wednesday, "miercoles"),
    THURSDAY(R.string.thursday, "jueves"),
    FRIDAY(R.string.friday, "viernes"),
    SATURDAY(R.string.saturday, "sabado");

    private static final /* synthetic */ a $ENTRIES = f.n(values());
    private final int label;
    private final String value;

    DaysOfWeek(int i, String str) {
        this.label = i;
        this.value = str;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public final int getLabel() {
        return this.label;
    }

    public final String getValue() {
        return this.value;
    }
}
