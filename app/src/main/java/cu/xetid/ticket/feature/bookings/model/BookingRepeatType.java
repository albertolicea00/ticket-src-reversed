package cu.xetid.ticket.feature.bookings.model;

import cu.xetid.ticket.R;

public enum BookingRepeatType {
    NONE(R.string.none), WEEK(R.string.days_of_week), DATE(R.string.date);

    private int label;

    BookingRepeatType(int label) { this.label = label; }
    public int getLabel() { return label; }
    public void setLabel(int label) { this.label = label; }
}
