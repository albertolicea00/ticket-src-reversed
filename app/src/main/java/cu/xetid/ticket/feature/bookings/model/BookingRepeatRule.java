package cu.xetid.ticket.feature.bookings.model;

import cu.xetid.ticket.R;

public enum BookingRepeatRule {
    FROM(1, R.string.start_of), TO(1, R.string.to_day), IN_RANGE(1, R.string.date_range),
    ALL_EXCEPT(2, R.string.all_date_except), ONLY_FOR(3, R.string.only_this_days),
    FOR_INTERVALS(7, R.string.for_intervals_days);

    private final int ruleType;
    private final int label;

    BookingRepeatRule(int ruleType, int label) { this.ruleType = ruleType; this.label = label; }
    public int getRuleType() { return ruleType; }
    public int getLabel() { return label; }
}
