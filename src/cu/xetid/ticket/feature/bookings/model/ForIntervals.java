package cu.xetid.ticket.feature.bookings.model;

import C8.f;
import cu.xetid.ticket.R;
import p021b9.a;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public enum ForIntervals {
    NONE("", R.string.none),
    DAY("d", R.string.day),
    WEEK("s", R.string.week),
    FORTNIGHT("q", R.string.fortnight),
    MONTH("m", R.string.month),
    QUARTER("t", R.string.quarter),
    SEMESTER("se", R.string.semester),
    YEAR("a", R.string.year);

    private static final /* synthetic */ a $ENTRIES = f.n(values());
    private String interval;
    private final int label;

    ForIntervals(String str, int i) {
        this.interval = str;
        this.label = i;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public final String getInterval() {
        return this.interval;
    }

    public final int getLabel() {
        return this.label;
    }

    public final void setInterval(String str) {
        k.f(str, "<set-?>");
        this.interval = str;
    }
}
