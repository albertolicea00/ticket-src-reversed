package cu.xetid.ticket.feature.bookings.model;

import C8.f;
import cu.xetid.ticket.R;
import p021b9.a;

/* JADX INFO: loaded from: classes.dex */
public enum BookingRepeatRule {
    FROM(1, R.string.start_of),
    TO(1, R.string.to_day),
    IN_RANGE(1, R.string.date_range),
    ALL_EXCEPT(2, R.string.all_date_except),
    ONLY_FOR(3, R.string.only_this_days),
    FOR_INTERVALS(7, R.string.for_intervals_days);

    private static final /* synthetic */ a $ENTRIES = f.n(values());
    private final int label;
    private final int ruleType;

    BookingRepeatRule(int i, int i8) {
        this.ruleType = i;
        this.label = i8;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public final int getLabel() {
        return this.label;
    }

    public final int getRuleType() {
        return this.ruleType;
    }
}
