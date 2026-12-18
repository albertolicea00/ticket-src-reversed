package cu.xetid.ticket.feature.bookings.model;

import cu.xetid.ticket.R;
import java.util.Objects;

public enum ForIntervals {
    NONE("", R.string.none), DAY("d", R.string.day), WEEK("s", R.string.week),
    FORTNIGHT("q", R.string.fortnight), MONTH("m", R.string.month), QUARTER("t", R.string.quarter),
    SEMESTER("se", R.string.semester), YEAR("a", R.string.year);

    private String interval;
    private final int label;

    ForIntervals(String interval, int label) { this.interval = interval; this.label = label; }
    public String getInterval() { return interval; }
    public void setInterval(String interval) { this.interval = Objects.requireNonNull(interval, "<set-?>"); }
    public int getLabel() { return label; }
}
