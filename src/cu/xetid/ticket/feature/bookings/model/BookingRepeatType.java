package cu.xetid.ticket.feature.bookings.model;

import C8.f;
import cu.xetid.ticket.R;
import p021b9.a;

/* JADX INFO: loaded from: classes.dex */
public enum BookingRepeatType {
    NONE(R.string.none),
    WEEK(R.string.days_of_week),
    DATE(R.string.date);

    private static final /* synthetic */ a $ENTRIES = f.n(values());
    private int label;

    BookingRepeatType(int i) {
        this.label = i;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public final int getLabel() {
        return this.label;
    }

    public final void setLabel(int i) {
        this.label = i;
    }
}
